package resources;

public enum APIResourcesENUM {

	
	AddPlaceAPI("/maps/api/place/add/json"),
	GetPlaceAPI("/maps/api/place/get/json"),
	deletePlaceAPI("/maps/api/place/delete/json");
	private String resource;
	
	APIResourcesENUM(String resource)
	{
		this.resource=resource;
	}
	public String getResources()
	{
		return resource;
	}
}
