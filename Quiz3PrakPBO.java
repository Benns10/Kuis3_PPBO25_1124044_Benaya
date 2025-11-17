import java.util.*;

class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Menu Utama");
        System.out.println("1. Tambah Angka");
        System.out.println("2. Tampilkan Rata-Rata");
        System.out.println("3. Tampilkan Nilai Maksimum");
        System.out.println("4. Tampilkan Nilai Minimum");
        System.out.println("5. Tampilkan Median");
        System.out.println("6. Tampilkan Daftar (Sorted)");
        System.out.println("0. Keluar");
        int menu = sc.nextInt();
        switch (menu) {
            case 1:
                add();
            case 2:
                getAverage();
            case 3:
                getMax();
            case 4:
                getMin();
            case 5:
                getMedian();
            case 6:

            case 0:
                break;
        }
    }
}

class EmptyListException extends Exception {
    public EmptyListException(){
        super("List IS Empty !!!");
    }
}

class InvalidListException extends Exception {
    public InvalidListException(){
        super("Not Number !!!");
    }
}

class ListUtil<T> {
    private T list;
    public void setList(T list) {
        this.list = list;
    }

    public List<T> getList() {
        return list;
    }

}

class CLIUtil {
    try {
        
    } catch (Exception e) {
        
    }
}

class StatisticList {
    void add(List<T> list){
        return list.add;
    }

    double getAverage() {
        try {
            
        } catch (Exception EmptyListException) {
            
        }
    }

    T getMax() {
        try {
            
        } catch (Exception EmptyListException) {
            
        }
    } 

    T getMin() {
        try {
            
        } catch (Exception EmptyListException) {
            
        }
    } 

    double getMedian() {
        
    }
}

