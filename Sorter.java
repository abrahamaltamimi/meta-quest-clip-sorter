//Sorter.java

/* Not made with ai btw :) */
import java.util.Scanner;
import java.io.File;

public class Sorter
{
    public static void main(String[] args)
    {
        File runningPath = new File(".");
        System.out.println("Current dir: " + runningPath.getAbsolutePath());

        Scanner input = new Scanner(System.in);

        System.out.println("This will MOVE all of the files to the new location, not copy, please ensure you don't turn off this pc and have a backup");
        System.out.println("Created by Abraham Al Tamimi and is under the GPLv3 ONLY License.");
        System.out.print("Please give the absolute path to your imported folder: ");
        File initialFolder = new File(input.nextLine());
        System.out.print("Please give the absolute path you want these files to move to: ");
        File endFolder = new File(input.nextLine());

        System.out.print("Please FULLY read: Files in the destination folder will be overwritten, are you sure you'd like to continue? Please ensure the target folder is empty. [IT IS HIGHLY RECOMMENDED TO KEEP ATLEAST 1 ADDITIONAL COPY OF THESE CLIPS UNTILL YOU CAN VERIFY THEY SORTED CORRECTLY] For yes, say true. For no, say False: ");
        boolean userPermission = input.nextBoolean();
        if (userPermission) {
            System.out.println("Proceeding...");
        } else {
            System.out.println("Cancelling");
        }

        if (!(endFolder.exists())) {
            endFolder.mkdir();
        }

        File[] clips = initialFolder.listFiles();
        String gameName;
        File destFile;
        File newLoc;

        if (userPermission & (clips != null)) 
        {
            for (File clip : clips) {
                gameName = checkGameName(clip);
                System.out.println("Sorting " + clip + " Moving the " + gameName + " clip to " + (endFolder.getAbsolutePath() + "/" + gameName));
                newLoc = new File(endFolder.getAbsolutePath() + "/" + gameName);
                if (!(newLoc.exists())) {
                    newLoc.mkdir();
                }
                    
                destFile = new File(newLoc.getAbsolutePath(), clip.getName());
                clip.renameTo(destFile);

            }
            System.out.println("Finished.");
        } else {
            System.out.println("There are no files in this folder, or no user permission has been granted.");
        }

    }

    public static String checkGameName(File item) 
    {
        //com.gameName.Studio
        String clipName = item.getName();
        int orgTypePart = clipName.indexOf('.');
        int studioPart = clipName.indexOf('.', orgTypePart + 1);
        String newGameName = clipName.substring(orgTypePart + 1, studioPart);
        return newGameName;
    }
}
