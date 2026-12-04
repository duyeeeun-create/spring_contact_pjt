package contact;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class ContactSearchService {
	
	//@Autowired
	//@Resource
	@Autowired
	@Qualifier("usedDao")
    private ContactDao contactDao;
	
    public ContactSearchService() {
		System.out.println("Default constructor");
	}
    
    //@Autowired
	public ContactSearchService(ContactDao contactDao) {
		System.out.println("contactDao" + contactDao);
		this.contactDao = contactDao;
	}
	
	public ContactSet searchContact(String name) {
		if(verify(name)) {
			
			return contactDao.select(name);
		}else {
			
			System.out.println("Contact information is available.");
		}
		return null;
	}

	
	public boolean verify(String name) {
		ContactSet contcatSet = contactDao.select(name);
		return contcatSet != null ? true : false;	
	}
	
	public void setContactDao(ContactDao contactDao) {
		this.contactDao = contactDao;
	}
	
	
	
}
