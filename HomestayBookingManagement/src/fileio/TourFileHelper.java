package fileio;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import model.Tour;

public class TourFileHelper implements IFileReadWrite<Tour>{

    private final String FILE = "src/fileio/Tours.txt";


    private Tour convert(String line)throws Exception{

        String[] p = line.split(",");

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        // the Tour model stores several numeric/boolean fields as strings,
        // so we keep them as strings when constructing the object
        return new Tour(

                p[0].trim(),
                p[1].trim(),
                p[2].trim(),
                p[3].trim(),            // price
                p[4].trim(),
                sdf.parse(p[5].trim()),
                sdf.parse(p[6].trim()),
                p[7].trim(),            // number_Tourist
                p[8].trim()             // booking flag

        );
    }


    @Override
    public List<Tour> read() throws Exception{

        List<Tour> list =
                new ArrayList<>();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(FILE));

        String line;

        while((line=br.readLine())!=null){

            list.add(convert(line));
        }

        br.close();

        return list;
    }


    @Override
    public boolean write(List<Tour> list) throws Exception{

        FileWriter fw =
                new FileWriter(FILE);

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        for(Tour t:list){

            fw.write(
                    t.getTourID()+","+
                    t.getTourName()+","+
                    t.getTime()+","+
                    t.getPrice()+","+
                    t.getHomeID()+","+
                    sdf.format(t.getDeparture_date())+","+
                    sdf.format(t.getEnd_date())+","+
                    t.getNumber_Tourist()+","+
                    t.getBooking()      // already a string representing true/false
            );

            fw.write("\n");
        }

        fw.close();

        return true;
    }

}