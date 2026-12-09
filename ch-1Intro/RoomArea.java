class Room{
    float length;
    float breadth;
    void getdata(float l , float b){
        length = l;
        breadth = b;
    }
}
class RoomArea{
    public static void main(String args[]){
        float area;
        Room r1 = new Room();
        room1.getdata(12, 30);
        area = r1.length * r1.breadth;
        System.out.println("Area of Room is: " + area);
    }
}