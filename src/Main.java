import java.io.*;
import java.io.PrintWriter;
import java_cup.runtime.Symbol;
import ast.*;

public class Main
{
	static public void main(String argv[])
	{
		Lexer l;
		Parser p;
		Symbol s;
		AstProgram ast;
		FileReader fileReader=null;
		PrintWriter fileWriter=null;
		String inputFileName = argv[0];
		String outputFileName = argv[1];
		
		try
		{
			/********************************/
			/* [1] Initialize a file reader */
			/********************************/
			fileReader = new FileReader(inputFileName);

			/********************************/
			/* [2] Initialize a file writer */
			/********************************/
			fileWriter = new PrintWriter(outputFileName);

			/******************************/
			/* [3] Initialize a new lexer */
			/******************************/
			l = new Lexer(fileReader);
			
			/*******************************/
			/* [4] Initialize a new parser */
			/*******************************/
			p = new Parser(l);

			/***********************************/
			/* [5] 3 ... 2 ... 1 ... Parse !!! */
			/***********************************/
			ast = (AstProgram) p.parse().value;

			/*************************/
			/* [6] Print the AST ... */
			/*************************/
			ast.printMe();

			/**********************************************************/
			/* [6.5] Semant the AST. Throws SemanticErrorException at */
			/*       the first semantic error.                        */
			/**********************************************************/
			ast.semantMe();

			/* Parsing and semantic analysis succeeded */
			fileWriter.print("OK");

			/*************************/
			/* [7] Close output file */
			/*************************/
			fileWriter.close();
			
			/*************************************/
			/* [8] Finalize AST GRAPHIZ DOT file */
			/*************************************/
			AstGraphviz.getInstance().finalizeFile();
    	}
		catch (LexicalErrorException e)
		{
			fileWriter.print("ERROR");
		}
		catch (SyntaxErrorException e)
		{
			fileWriter.print("ERROR(" + e.getLine() + ")");
		}
		catch (SemanticErrorException e)
		{
			fileWriter.print("ERROR(" + e.getLine() + ")");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{	
			try{
				if (fileReader != null) fileReader.close();
				if (fileWriter != null) fileWriter.close();
			}
			catch (IOException e)
			{
				e.printStackTrace();
			}
			
		}
	}
}


