import random
import matplotlib.pyplot as plt

x = 0
y = 0

x_pos = [0]
y_pos = [0]

for i in range(100):
    step = random.choice(['up','down','left','right'])

    if step == 'up':
        y += 1
    elif step == 'down':
        y -= 1
    elif step == 'left':
        x -= 1
    else:
        x += 1

    x_pos.append(x)
    y_pos.append(y)

plt.plot(x_pos,y_pos)
plt.title("Drunk Man Random Walk")
plt.show()