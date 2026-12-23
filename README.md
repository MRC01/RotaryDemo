# RotaryDemo

This is a simple Java 2D graphics demo using an animated Wankel rotary engine.

The Java code & graphics are simple,
though it was a bit tricky to figure out how to do it right,
avoiding screen flicker.
Java has been around long enough,
there's a thousand different ways to draw graphics.
All of them work but some work better than others.
The documentation can be confusing because it's not always clear
what version and method they're talking about.
And the official docs & tutorials skip over these basics.
In this code I got something working
that was simple, minimizes drawing, and doesn't flicker.
So it seems correct.

The rotary engine animation was a challenging math exercise
to get the shapes, the way they fit together and move.

The animation runs off the system clock,
should it should run at the same speed on any system regardless of its CPU clock speed.

To compile this you need the JDK (not just the JRE).
Any version of JDK 1.8 or later should work.

To compile:

javac RotaryDemo/*.java

To build the JAR:

jar -cfe RotaryDemo.jar RotaryDemo.RotaryDemoMain RotaryDemo/*.class

To run this:

java -jar RotaryDemo.jar
