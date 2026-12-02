package oopspackage;
class TvRemote
{
	public void channelMethod()
	{
		System.out.println("Channel method");
	}
	public void volumeMethod()
	{
		System.out.println("Volume method");
	}
}
class SmartTv extends TvRemote
{
	public void Netflix()
	{
		System.out.println("Netflix method");
	}
	
	
}
class Tv extends SmartTv
{
	public void entertainment()
	{
		System.out.println("Entertainment method");
	}
}

public class MultilevelTvpgm {

	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.entertainment();
		ob.Netflix();
		ob.channelMethod();
		ob.volumeMethod();

	}

}
