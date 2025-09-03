import static org.junit.Assert.assertEquals;

import org.example.Main;
import org.example.exceptions.IncompatibleOptionsInInputException;
import org.example.exceptions.IncorrectExecutionOptionException;
import org.example.exceptions.IncorrectOptionsOrderException;
import org.example.exceptions.NoInputFileException;
import org.example.validators.InputFilePathValidator;
import org.example.validators.OutputDirectoryValidator;
import org.example.validators.PrefixValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class MainTest {

	@Test
	public void testImcompatibleOptions() {
		String[][] args = {{"-s","-f"},{"-f","-s"}};
		for(String[] arg : args) {
		IncompatibleOptionsInInputException thrown = Assertions.assertThrows(IncompatibleOptionsInInputException.class, () -> {
	           Main.main(arg);
	  });
		}
	}
	
	@Test
	void testNoInputFile() {
		String[][] args = {{"-s", "-p", "prefix_"},{"-f","-a"}};
		for(String[] arg : args) {
		NoInputFileException thrown = Assertions.assertThrows(NoInputFileException.class, () -> {
	           Main.main(arg);
	  });
		}
	}
	
	@Test
	void testIncorrectExecutionOption() {
		String[][] args = {{"-s", "-g", "mixed_input.txt"},{"-f","-r","integers_input.txt"}};
		for(String[] arg : args) {
		IncorrectExecutionOptionException thrown = Assertions.assertThrows(IncorrectExecutionOptionException.class, () -> {
	           Main.main(arg);
	  });
		}
	}
	
	@Test
	void testIncorrectOptionsOrder() {
		String[][] args = {{"-s", "mixed_input.txt" , "-a"},{"-f","integers_input.txt", "-a"}};
		for(String[] arg : args) {
		IncorrectOptionsOrderException thrown = Assertions.assertThrows(IncorrectOptionsOrderException.class, () -> {
	           Main.main(arg);
	  });
		}
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"C:/Users/Saphitree/Documents/DataFromFileFilter/src/main/resources/output", "C:/Users/Saphitree/Documents", "/", "/home/root/"})
	void testOutputDirectoryFormat(String outputDirectory) { 
		outputDirectory=OutputDirectoryValidator.correctOutputDirectory(outputDirectory);
		Assertions.assertTrue(OutputDirectoryValidator.isOutputDirectoryValid(outputDirectory));
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"src/main/resources/output", "C:\\Users\\Saphitree\\Documents", "jijij"})
	void testOutputDirectoryIncorrectFormat(String outputDirectory) { 
		outputDirectory=OutputDirectoryValidator.correctOutputDirectory(outputDirectory);
		Assertions.assertFalse(OutputDirectoryValidator.isOutputDirectoryValid(outputDirectory));
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"1234", "1234prefix", "1234prefix12", "12prefix!", "@prefix@"})
	void testPrefixFormat(String prefix) { 
		Assertions.assertTrue(PrefixValidator.isPrefixValid(prefix));
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"1234\\/g", "1234p\\.refix", "1234pre?fix12", "12prefix:", "@prefix|@","gyg\"nj"})
	void testPrefixIncorrectFormat(String prefix) { 
		Assertions.assertFalse(PrefixValidator.isPrefixValid(prefix));
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"src/main/resources/input/mixed_input.txt", "C:/Users/Saphitree/Documents/DataFromFileFilter/src/main/resources/input/mixed_input.txt", "/file.txt", "/home/file.txt"})
	void testInputFilePathFormat(String inputFilePath) { 
		Assertions.assertEquals(InputFilePathValidator.validateInputFile(inputFilePath),inputFilePath);
	}
	
	@Test
	void testInputFileFormat() { 
		Assertions.assertEquals(InputFilePathValidator.validateInputFile("mixed_input.txt"),"src/main/resources/input/mixed_input.txt");
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"home/root/mixed_input.txt", "src/mixed_input.txt", "/home/file","/"})
	void testInputFilePathIncorrectFormat(String inputFilePath) { 
		Assertions.assertEquals(InputFilePathValidator.validateInputFile(inputFilePath),null);
	}

}
