import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
// import java.util.Scanner;

//lox class it contain all string comparisons functions 
class Lox {
	private static boolean hadError = false;

	public static void main(String[] args) throws IOException {
		if(args.length > 1) {
			System.out.println("Usage : jlox [script]");
			System.exit(64);
		}else if(args.length == 1){
			runFile(args[0]);
		}else{
			runPrompt();
		}
	}

	//running file directly from the command line.
	private static void runFile(String path) throws IOException {
		byte[] bytes = Files.readAllBytes(Paths.get(path));
		run(new String(bytes , Charset.defaultCharset()));
		if(hadError) System.exit(65);
	}

	//line by line interpreting with interactive surrounding
	private static void runPrompt() throws IOException {
		InputStreamReader input = new InputStreamReader(System.in);
		BufferedReader reader = new BufferedReader(input);

		//it reads one line at a time and continue
		for(;;){
			System.out.print("> ");
			String line = reader.readLine();
			if(line == null) break;
			run(line);
			hadError = false;
		}
	}

	//running the line/string
	private static void run(String source) {
		Scanner scanner = new Scanner(source);
		List<Token> tokens = scanner.scanTokens();

		//just printing for now
		for(Token token : tokens){
			System.out.printin(token);
		}
	}

	//error handling
	static void error(int line , String message){
		report(line , "" , message);
	}

	//reporting the error in the best possible way
	private static void report(int line , String where , String message){
		System.err.println("[line" + line + "] Error" + where + ": " + message);
		hadError = true;
	}
}


//var language = "lox" ;
//lexemes = var , language , = , lox , ;
// have some meaning to the language interpreter (short sequences)

//When we take the lexeme and bundle it together with that other data, the result is a token.