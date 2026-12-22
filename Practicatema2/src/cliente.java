/**
 * Representa a un cliente del banco con su DNI, nombre y dirección.
 * @author José Reina Llera
 */
public class cliente
/**
 * Crea un nuevo cliente con los datos indicados.
 * @param dni Documento nacional de identidad del cliente.
 * @param nombre Nombre y apellidos del cliente.
 * @param direccion Dirección postal del cliente.
 */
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
