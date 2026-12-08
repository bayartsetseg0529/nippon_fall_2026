/**
 * Picture — хэд хэдэн дүрснээс бүтсэн зураг: байшин ба нар.
 */
public class House {
    private Square wall;
    private Square window;
    private Triangle roof;
    private Circle sun;
    private Circle blueCircle;

    /** Зургийн дүрсүүдийг үүсгэнэ (одоохондоо харагдахгүй). */
    public House() {
        wall = new Square();
        wall.moveHorizontal(-180);
        wall.moveVertical(80);
        wall.changeSize(120);
        wall.changeColor("red");

        window = new Square();
        window.moveHorizontal(-160);
        window.moveVertical(110);
        window.changeSize(40);
        window.changeColor("black");

        roof = new Triangle();
        roof.moveHorizontal(-20);
        roof.moveVertical(15);
        roof.changeSize(60, 160);
        roof.changeColor("green");

        sun = new Circle();
        sun.moveHorizontal(280);
        sun.moveVertical(50);
        sun.changeSize(70);
        sun.changeColor("yellow");
        
        blueCircle = new Circle();
        blueCircle.moveHorizontal(180);
        blueCircle.moveVertical(35);
        blueCircle.changeSize(55);
        blueCircle.changeColor("blue");
        
    }
    public void setNight() {
        wall.changeColor("gray");
        window.changeColor("yellow");
        roof.changeColor("black");
        sun.makeInvisible();
    }
    public void setDay() {
        wall.changeColor("red");
        window.changeColor("black");
        roof.changeColor("green");
        sun.makeVisible();
    }


    public void draw() {
        wall.makeVisible();
        window.makeVisible();
        roof.makeVisible();
        sun.makeVisible();
        blueCircle.makeVisible();
    }
}