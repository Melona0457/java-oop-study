import java.util.Scanner;

abstract class Shape {
    private Shape next;

    public Shape() {next = null;}

    public void setNext(Shape obj) {next = obj;}

    public Shape getNext() {return next;}

    public abstract void draw();
}

class Line extends Shape {
    @Override
    public void draw() {
        System.out.println("Line");
    }
}
class Rect extends Shape {
    @Override
    public void draw() {
        System.out.println("Rect");
    }
}
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Circle");
    }
}

class GraphicEditor {
    private String name;
    Scanner scanner = new Scanner(System.in);
    private Shape head = null;
    private Shape tail = null;

    public GraphicEditor(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println("그래픽 에디터 " + name + "을(를) 실행합니다.");
        while(true) {
            System.out.print("삽입(1), 삭제(2), 모두 보기(3), 종료(4)>> ");
            int num = scanner.nextInt();
            switch(num) {
                case 1:
                    System.out.print("Line(1), Rect(2), Circle(3)>> ");
                    int subNum = scanner.nextInt();
                    insert(subNum);
                    break;
                case 2:
                    System.out.println("삭제할 도형의 위치 >> ");
                    int delNum = scanner.nextInt();
                    delete(delNum);
                    break;
                case 3:
                    print();
                    break;
                case 4:
                    System.out.println(name + "을(를) 종료합니다.");
                    return;
                default:
                    System.out.println("잘못 입력하셨습니다.");
            }
        }
    }

    public void insert(int subNum) {
        Shape shape;
        switch(subNum) {
            case 1:
                shape = new Line();
                break;
            case 2:
                shape = new Rect();
                break;
            case 3:
                shape = new Circle();
                break;
            default:
                System.out.println("잘못 입력하셨습니다.");
                return;
        }
        if(head == null) {
            head = shape;
            tail = head;
        }
        else {
            tail.setNext(shape);
            tail = shape;
        }
    }

    public void delete(int delNum) {
        Shape where = head;
        Shape a = head;
        int i;
        if(delNum == 1) {
            if(head==tail) {
                head = null;
                tail = null;
                return;
            }
            else {
                head = head.getNext();
                return;
            }
        }
        for(i=1; i < delNum; i++) {
            a = where;
            where = where.getNext();
            if(where == null) {
                System.out.println("삭제할 수 없습니다.");
                return;
            }
        }
        if(i==delNum) {
            a.setNext(where.getNext());
            tail = a;
        }
        else {
            a.setNext(where.getNext());
        }
    }
    public void print() {
        Shape shape = head;
        while(shape != null) {
            shape.draw();
            shape = shape.getNext();
        }
    }
}

public class Ch5_12 {
    public static void main(String[] args) {
        GraphicEditor graphicEditor = new GraphicEditor("happy");
        graphicEditor.run();
    }
}