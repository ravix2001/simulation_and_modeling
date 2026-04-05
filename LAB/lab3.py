import numpy as np
import matplotlib.pyplot as plt

V0 = 10
R = 1000
C = 0.001

t = np.linspace(0,5,100)

V = V0 * np.exp(-t/(R*C))

plt.plot(t,V)
plt.xlabel("Time")
plt.ylabel("Voltage")
plt.title("Capacitor Discharge")
plt.show()