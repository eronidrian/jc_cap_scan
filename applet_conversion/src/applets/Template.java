package applets ;
import javacard.framework.*;
import javacardx.crypto.*;
import javacard.security.*;

public class Template extends javacard.framework.Applet {
    protected Template(byte[] buffer, short offset, byte length){
        // register this instance
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) throws ISOException {
        // applet instance creation
        new Template(bArray, bOffset, bLength);
    }

    public boolean select() {
        return true ;
    }

    public void process (APDU apdu) throws ISOException {
         if (selectingApplet()) {
            return ;
        }

        ISOException.throwIt((short) 66);

    }
}
