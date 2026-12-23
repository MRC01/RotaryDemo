/*
 * File: MainPanel.java
 *
 * Draws the animated Rotary in action!
*/

package RotaryDemo;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.*;
import javax.swing.event.*;

/**
  * This is JPanel that contains the drawing.
*/
class MainPanel extends JPanel
{
	RotaryAnimation	rAnim;
	int				xSize, ySize;

	public void init(int xs, int ys)
	{
		xSize = xs;
		ySize = ys;
		setBackground(Color.BLACK);
		rAnim = new RotaryAnimation(xSize, ySize);
		rAnim.init();
	}

	public Dimension getPreferredSize()
	{
		return new Dimension(xSize, ySize);
	}

	// override paint
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		rAnim.draw(g);
	}

	// Increments the animation to the next stage.
	public void inc()
	{
		inc(1);
	}
	public void inc(int steps)
	{
		rAnim.inc(steps);
		repaint();
	}
}
