package take1;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

class EnvHandler{
	public static Map<String,String> load(String path){
		Map<String,String> map = new HashMap<>();
		try{
			for(String line: Files.readAllLines(Path.of(path))){
				line = line.strip();
				if(line.isEmpty()||line.startsWith("#"))continue;

				int eq = line.indexOf('=');
				String key = line.substring(0,eq).trim();
				String value = line.substring(eq+1,line.length()).trim();
				map.put(key,value);


			}
		}catch(Exception e){
			System.out.println("problem occured"+e);
			
		}
		return map;
	}

}
