package lab6;

public class RegistrationPlateFactory {
	static int index = 0;
	private static String[] registrationPlates = {
			 "LA05 XYZ", // London 
			 "NG58 JKL", // Nottingham 
//			 "MA13 HYP", // Manchester 
//			 "BX06 TUV", // Birmingham 
//			 "CF67 QRS", // Cardiff 
//			 "YS09 PQR", // Yorkshire 
//			 "WD21 NML", // Exeter area (Western region)
//			 "KR16 FGH", // Northampton
//			 "SJ04 UVW", // Glasgow 
//			 "LV22 ABC", // Liverpool
//			 "WX19 XYZ"  // Bristol 
			};
	
	public static RegistrationPlate getNextRegistrationPlate() {
		index++;
		if (index >= registrationPlates.length) {
			throw new IllegalArgumentException();
		}
		else {
			RegistrationPlate regPlate = new RegistrationPlate(registrationPlates[index]);
			return regPlate;
			}
		}
		


}
