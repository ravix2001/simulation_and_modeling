import numpy as np
import matplotlib.pyplot as plt

m = 1
k = 10
c = 0
# if c=0, undamped oscillation

t = np.linspace(0,10,100)

omega = np.sqrt(k/m - (c/(2*m))**2)

x = np.exp(-(c/(2*m))*t) * np.cos(omega*t)

plt.plot(t,x)
plt.xlabel("Time")
plt.ylabel("Displacement")
plt.title("Spring Mass System")
plt.show()