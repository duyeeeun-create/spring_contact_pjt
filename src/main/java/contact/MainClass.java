package contact;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		
		/*
		 * IOC 컨테이너 생성
		 * */
		
		GenericXmlApplicationContext ctx =
				new GenericXmlApplicationContext("classpath:appCtx.xml");
		
		/*
		 * 샘플 데이터
		 * */
		 InitSampleData initSampleData=	ctx.getBean("initSampleData", InitSampleData.class);
		 String[] names = initSampleData.getNames();
		 String[] phoneNumbers = initSampleData.getPhoneNumbers();
	 
		 /*데이터 등록*/
		 ContactRegisterService contactRegisterService=
		 ctx.getBean("registerService",ContactRegisterService.class);
		 
		 for (int i = 0; i < names.length; i++) {
			ContactSet contactSet = new ContactSet(names[i], phoneNumbers[i]);
			contactRegisterService.register(contactSet);	 
		}
		 /*데이터 조회*/
		 ContactSearchService contactSearchService=
		 ctx.getBean("searchService", ContactSearchService.class);
		 
		 ContactSet contactSet=	 contactSearchService.searchContact("두예은");
		 System.out.println(contactSet.getName());
		 System.out.println(contactSet.getPhoneNumber());
		 
		 contactSet= contactSearchService.searchContact("손흥민");
		 System.out.println(contactSet.getName());
		 System.out.println(contactSet.getPhoneNumber());
		 
		 contactSet= contactSearchService.searchContact("김연경");
		 System.out.println(contactSet.getName());
		 System.out.println(contactSet.getPhoneNumber());
		 
	}

}
