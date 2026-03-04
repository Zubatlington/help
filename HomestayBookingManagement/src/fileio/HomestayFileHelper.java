package fileio;

import java.io.*;
import java.util.*;
import model.Homestay;

public class HomestayFileHelper implements IFileReadWrite<Homestay> {

    private final String FILE = "src/fileio/Homestays.txt";

    private Homestay convert(String line) {

        String[] p = line.split("-", 5);

        return new Homestay(
                p[0].trim(),
                p[1].trim(),
                p[2].trim(),
                p[3].trim(),
                p[4].trim()
        );
    }

    @Override
    public List<Homestay> read() throws Exception {

        List<Homestay> list = new ArrayList<>();

        BufferedReader br
                = new BufferedReader(
                        new FileReader(FILE));

        String line;

        while ((line = br.readLine()) != null) {

            list.add(convert(line));
        }

        br.close();

        return list;
    }

    @Override
    public boolean write(List<Homestay> list) throws Exception {

        FileWriter fw
                = new FileWriter(FILE);

        for (Homestay h : list) {

            fw.write(
                    h.getHomeID() + "-"
                    + h.getHomeName() + "-"
                    + h.getRoomNumber() + "-"
                    + h.getAddress() + "-"
                    + h.getMaximumCapacity()
            );

            fw.write("\n");
        }

        fw.close();

        return true;
    }

}
