
public class cliente
{
	private String DNI;
	private String Nombre;
	private String Direccion;
	public cliente(String DNI, String Nombre, String Direccion) {
		this.DNI=DNI;
		this.Nombre=Nombre;
		this.Direccion=Direccion;
	}
	public String getDNI()
	{
		return DNI;
	}
	public void setDNI(String dNI)
	{
		DNI = dNI;
	}
	public String getNombre()
	{
		return Nombre;
	}
	public void setNombre(String nombre)
	{
		Nombre = nombre;
	}
	public String getDireccion()
	{
		return Direccion;
	}
	public void setDireccion(String direccion)
	{
		Direccion = direccion;
	}

}
