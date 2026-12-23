/*
 * File: RotaryDemo.java
 *
 * Demonstration of rotary engine in action.
*/

package RotaryDemo;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.*;
import javax.swing.event.*;
import java.lang.System.*;

/**
  * RotaryDemoMain: main entry point class.
  *		Creates a JFrame, puts the Panel into it, and runs the animation.
*/
public class RotaryDemoMain extends Object
{
	public static void main(String args[])
	{
		int			xSize, ySize;
		long		milliPause = 10,
					ts1, ts2;
		double		aspRatio = 0.8;
		JFrame		f;
		MainPanel	mp;

		// Get cmd line args, if any
		if (args.length >= 1)
			xSize = Integer.parseInt(args[0]);
		else
			xSize = 640;
		ySize = (int)Math.round(xSize / aspRatio);

		f = new JFrame("Rotary Engine Demo");
		f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		f.setSize(xSize, ySize);
		mp = new MainPanel();
		mp.init(xSize, ySize);
		f.add(mp);
		f.pack();
		f.setVisible(true);
		// Run the animation
		while (true)
		{
			// Get the current timestamp
			ts1 = System.currentTimeMillis();

			// Advance the animation
			mp.inc();

			// Wait for next time chunk (on real time clock)
			ts2 = System.currentTimeMillis();
			if (ts2 - ts1 < milliPause)
			{
				try
				{
					Thread.sleep(milliPause - (ts2 - ts1));
				}
				catch (InterruptedException e)
				{
					;
				}
			}
		}
	}
}
