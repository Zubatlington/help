package fileio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import model.Booking;

public class BookingFileHelper implements IFileReadWrite<Booking>{

    private final String FILE = "src/fileio/Bookings.txt";


    private Booking convertToBooking(String str)throws Exception{

        String[] p = str.split(",");

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        Booking b = new Booking();

        b.setBookingID(p[0].trim());
        b.setFullName(p[1].trim());
        b.setTourID(p[2].trim());
        b.setBooking_date(
                sdf.parse(p[3].trim()));
        b.setPhone(p[4].trim());

        return b;
    }


    @Override
    public List<Booking> read() throws Exception{

        List<Booking> list =
                new ArrayList<>();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(FILE));

        String line;

        while((line = br.readLine()) != null){

            list.add(convertToBooking(line));

        }

        br.close();

        return list;
    }


    @Override
    public boolean write(List<Booking> list) throws Exception{

        FileWriter fw =
                new FileWriter(FILE);

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        for(Booking b : list){

            fw.write(
                    b.getBookingID()+","+
                    b.getFullName()+","+
                    b.getTourID()+","+
                    sdf.format(b.getBooking_date())+","+
                    b.getPhone()
            );

            fw.write("\n");
        }

        fw.close();

        return true;
    }

}