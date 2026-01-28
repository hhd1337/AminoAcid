import domain.ProteinSequence;
import excel.MasterAminoSheet;
import excel.ProteinSheetWriter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.InputStream;

public class ProteinExcelApplication {

    public static void main(String[] args) throws Exception {
        // classpath에서 리소스 읽기
        try (InputStream is = ProteinExcelApplication.class
                .getResourceAsStream("/amino_properties.xlsx");
             XSSFWorkbook masterWb = new XSSFWorkbook(is)) {

            var masterSheet = masterWb.getSheetAt(0);
            MasterAminoSheet master = new MasterAminoSheet(masterSheet);

            XSSFWorkbook resultWb = new XSSFWorkbook();
            ProteinSheetWriter writer = new ProteinSheetWriter(master);

            // 예시 서열
            ProteinSequence seq = ProteinSequence.of("MSDSNQGNNQQNYQQYSQNGNQQQGNNRYQGYQAYNAQAQPAGGYYQNYQGYSGYQQGGYQQYNPDAGYQQQYNPQGGYQQYNPQGGYQQQFNPQGGRGNYKNFNYNNNLQGYQAGFQPQSQGMSLNDFQKQQKQAAPKPKKTLKLVSSSGIKLANATKKVGTKPAESDKKEEEKSAETKEPTKEPTKVEEPVKKEEKPVQTEEKTEEKSELPKVEDLKISESTHNTNNANVTSADALIKEQEEEVDDEVVNDMFGGKDHVSLIFMGHVDAGKSTMGGNLLYLTGSVDKRTIEKYEREAKDAGRQGWYLSWVMDTNKEERNDGKTIEVGKAYFETEKRRYTILDAPGHKMYVSEMIGGASQADVGVLVISARKGEYETGFERGGQTREHALLAKTQGVNKMVVVVNKMDDPTVNWSKERYDQCVSNVSNFLRAIGYNIKTDVVFMPVSGYSGANLKDHVDPKECPWYTGPTLLEYLDTMNHVDRHINAPFMLPIAAKMKDLGTIVEGKIESGHIKKGQSTLLMPNKTAVEIQNIYNETENEVDMAMCGEQVKLRIKGVEEEDISPGFVLTSPKNPIKSVTKFVAQIAIVELKSIIAAGFSCVMHVHTAIEEVHIVKLLHKLEKGTNRKSKKPPAFAKKGMKVIAVLETEAPVCVETYQDYPQLGRFTLRDQGTTIAIGKIVKIAE");
            writer.writeProteinSheet(resultWb, seq, "Protein1");

            try (FileOutputStream fos = new FileOutputStream("protein_result.xlsx")) {
                resultWb.write(fos);
            }
        }
    }
}
