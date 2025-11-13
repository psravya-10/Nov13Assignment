
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
public class CountWord {


	public static void main(String args[]) {
		String filepath = "C:\\chubb_workspace\\India\\src\\input.txt"; 
		
        try {
            long count = Files.lines(Paths.get(filepath))       
                    .map(String::toLowerCase)                  // making all to lower
                    .flatMap(line -> Arrays.stream(line.split("\\s+"))) 
                    .filter(word -> word.equals("india"))      
                    .count();                                  

            System.out.println("Total occurrences of 'india': " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
	}}
//		int cnt = 0;
//		
//		try( BufferedReader br = new BufferedReader(new FileReader(filepath))){
//				String line;
//				while((line = br.readLine())!=null) {
//					line = line.toLowerCase();
//					String[] words = line.split("\\s+");
//					for(String word : words) {
//						if(word.equals("india")) cnt++;
//					}
//					
//				}
//				System.out.println(cnt);
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}

//        int count = 0;
//
//        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//            String line;
//
//            while ((line = br.readLine()) != null) {
//                
//                String lowerLine = line.toLowerCase();
//
//                
//                int index = 0;
//                while ((index = lowerLine.indexOf("india", index)) != -1) {
//                    count++;
//                    index += "india".length(); 
//                }
//            }
//
//            System.out.println("Total occurrences of 'india': " + count);
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//		
//	}
	


