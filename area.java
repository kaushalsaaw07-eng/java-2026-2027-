class area
{int r;
void displaydetails()
{System.out.println("area="+(3.14*r*r));
}
public static void main(String[] args)
{area a1=new area();
a1.r=10;
a1.displaydetails();
}
}