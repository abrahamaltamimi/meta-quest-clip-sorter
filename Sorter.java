//Sorter.java

/*
    meta-quest-clip-sorter  Sorts your meta quest clips into folders based on their file name.
    Copyright (C) 2026  Abraham Al Tamimi

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, only version 3 of the License.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/

import java.util.Scanner;
import java.io.File;

public class Sorter
{
    public static void main(String[] args)
    {
        //Informs the user of the current directory that the file is running in
        File runningPath = new File(".");
        System.out.println("Current dir: " + runningPath.getAbsolutePath());

        Scanner input = new Scanner(System.in);

        //GPLv3 Only Notice
        System.out.println("meta-quest-clip-sorter  Sorts your meta quest clips into folders based on their file name.\nCopyright (C) 2026  Abraham Al Tamimi\n\nThis program is free software: you can redistribute it and/or modify\nit under the terms of the GNU General Public License as published by\nthe Free Software Foundation, only version 3 of the License.\nThis program is distributed in the hope that it will be useful,\nbut WITHOUT ANY WARRANTY; without even the implied warranty of\nMERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the\nGNU General Public License for more details.\n\nYou should have received a copy of the GNU General Public License\nalong with this program.  If not, see <https://www.gnu.org/licenses/>.");

        System.out.println("This will MOVE all of the files to the new location, not copy, please ensure you don't turn off this pc and have a backup");
        /* System.out.println("Created by Abraham Al Tamimi and is under the GPLv3 ONLY License."); */
        System.out.print("Please give the absolute path to your imported folder: ");
        File initialFolder = new File(input.nextLine());
        System.out.print("Please give the absolute path you want these files to move to: ");
        File endFolder = new File(input.nextLine());

        //Just a basic permission ask, alongside some general notices.
        System.out.print("Please FULLY read: This program was intended for meta quest clips made using the built in recorder with the format name com.gameName.gameStudio dateAndTime, this will likely not work with third party recorders. Files in the destination folder will be overwritten, are you sure you'd like to continue? Please ensure the target folder is empty. [AS WITH ANY FILE OPERATION, IT IS HIGHLY RECOMMENDED TO KEEP ATLEAST 1 ADDITIONAL COPY OF THESE CLIPS UNTILL YOU CAN VERIFY THEY SORTED CORRECTLY] For yes, say true. For no, say False: ");
        boolean userPermission = input.nextBoolean();
        if (userPermission) {
            System.out.println("Proceeding...");
        } else {
            System.out.println("Cancelling, some basic actions like initializing some variables will happen but no files should be modified.");
        }

        //Makes the directory if it doesn't already it exists.
        if (!(endFolder.exists()) && userPermission) {
            endFolder.mkdir();
        }

        //Basic initialization for some vars before used in the for statement and also saves all the file names into an array of Files.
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
        } else if (!userPermission) {
            System.out.println("No user permission was granted.");
        } else if (clips == null) {
            System.out.println("There are no files in this folder.");
        } else {
            System.out.println("Unknown error. Please make an issue at the github page.");
        }

        System.out.println("Thank you for using my program! I hope it could be of great use to you.");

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
