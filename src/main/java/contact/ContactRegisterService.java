package contact;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class ContactRegisterService {
	
	//@Autowired == @Resource
	//@Autowired // 생성자(*) , 멤버필드에 적용, 메서드
	//@Resource //  멤버필드에 적용, 메서드
	//@Resource
	@Autowired
	@Qualifier("usedDao")
    private ContactDao contactDao;
	
	public ContactRegisterService() {
		System.out.println("Default constructor");
	}
	
	//@Autowired //묶어준다
	public ContactRegisterService(ContactDao contactDao) {
		System.out.println("contactDao" + contactDao);
		this.contactDao = contactDao;
	}
	
	public void register(ContactSet contactSet) {		
		String name = contactSet.getName();
		if(verify(name)) {
			
			contactDao.insert(contactSet);
		}else {
			
			System.out.println("The Name is already registeted.");
		}
		
		
	}
	
	public boolean verify(String name) {			
		ContactSet contactSet =	contactDao.select(name);
		return contactSet == null ? true : false;
			
	}
	
	public void setContactDao(ContactDao contactDao) {
		this.contactDao = contactDao;
	}

}
