import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

class Product{
    private String name;
    private int price;
    private int stock;

    public Product(String name,int price,int stock){
        this.name = name;
        this.price=price;
        this.stock=stock;
    }

    public String getName(){
        return name;
    }
    public int getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public String toString(){
        return "상품명: "+name+" | 가격: "+price+"원 | 재고: "+stock+"개";
    }
}
class Inventory{
    private HashMap<String,Product> prodcuts = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    private final String FILE_NAME = "C:/JavaStudy/JavaProject(Intellij)/shopprogram/products.txt";

     public Inventory() throws IOException {
        loadProducts();
    }

    public void addProduct(String name,int price,int stock){
        if(!prodcuts.containsKey(name)){ //상품 중복 등록 방지 기능
            prodcuts.put(name,new Product(name,price,stock));
        }
        else{
            System.out.println("등록하시려는 상품이 이미 등록되어 있습니다.");
        }
    }
    public void showProducts(){
        if(prodcuts.isEmpty()){
            System.out.println("현재 등록된 상품이 없습니다.");
            return;
        }
        System.out.println("===현재 관리중인 모든 상품 정보 출력===");
        for(Product p : prodcuts.values()){
            System.out.println(p);
        }
    }
    public void updateProduct(String updateName){
        if(!prodcuts.containsKey(updateName)){
            System.out.println("해당 상품은 등록되어 있지 않습니다.");
            return;
        }
        for(Product p : prodcuts.values()){
            if(p.getName().equals(updateName)){
                while(true){
                    System.out.println("[1] 상품명 변경");
                    System.out.println("[2] 상품 가격 변경");
                    System.out.println("[3] 상품 재고 변경");
                    System.out.println("[4] 해당 상품 수정 종료");
                    System.out.println("선택: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    if(num == 4){
                        break;
                    }
                    switch (num){
                        case 1:
                            String beforeName = p.getName();
                            System.out.println("변경할 상품명 입력: ");
                            String name = sc.nextLine();
                            p.setName(name);

                            prodcuts.remove(beforeName);
                            prodcuts.put(name,p);
                            System.out.println(beforeName+"에서 "+p.getName()+"으로 상품명 재등록 완료");
                            break;
                        case 2:
                            int beforePrice = p.getPrice();
                            System.out.println("변경할 상품 가격 입력: ");
                            int price = sc.nextInt();
                            sc.nextLine();
                            p.setPrice(price);
                            System.out.println(beforePrice+"에서 "+p.getPrice()+"으로 상품 가격 재등록 완료");
                            break;
                        case 3:
                            int beforeStock = p.getStock();
                            System.out.println("변경할 상품 재고 입력: ");
                            int stock = sc.nextInt();
                            sc.nextLine();
                            p.setStock(stock);
                            System.out.println(beforeStock+"에서 "+p.getStock()+"으로 상품 재고 재등록 완료");
                            break;
                    }
                }
            }
        }
        while(true){
            System.out.println("다른 상품의 정보도 수정하시려면 Y,상품 수정 기능을 종료하시려면 N 입력");
            String answer = sc.nextLine();
            if(answer.equals("Y")){
                System.out.println("수정할 상품명 입력:");
                String Name = sc.nextLine();
                this.updateProduct(Name);
                return;
            }
            else if(answer.equals("N")){
                return;
            }
            else{
                System.out.println("Y/N으로 입력하세요");
            }
        }
    }
    public void removeProduct(String deleteName){
        if(!prodcuts.containsKey(deleteName)){
            System.out.println("해당 상품은 등록되어 있지 않습니다.");
            return;
        }
        else{
            prodcuts.remove(deleteName);
            System.out.println("해당 상품을 삭제했습니다.");
            this.showProducts();
        }
    }
    public void saveProducts() throws FileNotFoundException {
         try(PrintWriter pw = new PrintWriter(FILE_NAME)){
             for(Product p : prodcuts.values()){
                 pw.println(p.getName()+","+p.getPrice()+","+p.getStock());
             }
             System.out.println("데어터 저장 완료");
         }catch (IOException e){
             e.getStackTrace();
         }
    }
    public void loadProducts() throws IOException {
         try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
             String line;
             while((line=br.readLine())!=null){
                 String[] data = line.split(",");
                 prodcuts.put(data[0],new Product(data[0],Integer.parseInt(data[1]),Integer.parseInt(data[2])));
             }
             System.out.println("이전 데이터 로드 완료");
         }catch(FileNotFoundException e){
             System.out.println("저장된 데이터 없음");
         }
         catch (IOException e){
             e.getStackTrace();
         }
    }
}
public class shopprogram {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        while(true){
            System.out.println("===쇼핑몰 재고 관리 시스템===");
            System.out.println("[1] 상품 등록"); //addProduct
            System.out.println("[2] 상품 목록 보기"); //showProducts
            System.out.println("[3] 상품 수정"); //updateProduct
            System.out.println("[4] 상품 삭제"); //removeProduct
            System.out.println("[0] 종료");
            System.out.println("선택: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 0){
                break;
            }
            switch (choice){
                case 1:
                    System.out.println("상품명 입력:");
                    String name = sc.nextLine();
                    System.out.println("상품 가격 입력:");
                    int price = sc.nextInt();
                    System.out.println("상품 재고 입력:");
                    int stock = sc.nextInt();
                    inventory.addProduct(name,price,stock);
                    break;
                case 2:
                    inventory.showProducts();
                    break;
                case 3:
                    System.out.println("수정할 상품명 입력:");
                    String updateName = sc.nextLine();
                    inventory.updateProduct(updateName);
                    break;
                case 4:
                    System.out.println("삭제할 상품명 입력:");
                    String deleteName = sc.nextLine();
                    inventory.removeProduct(deleteName);
            }
        }
        inventory.saveProducts();
        System.out.println("프로그램을 종료합니다.");
    }
}
