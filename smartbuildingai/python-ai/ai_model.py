import sys
import cv2
import numpy as np

img = cv2.imread(sys.argv[1])
h, w, _ = img.shape
brightness = np.mean(img)

area = int((h * w) / 500)

if brightness > 140:
    bhk = "3 BHK"
    floors = 2
elif brightness > 100:
    bhk = "2 BHK"
    floors = 1
else:
    bhk = "1 BHK"
    floors = 1

cost = area * 2000

plot = "East Facing" if w > h else "North Facing"

print(f"{area},{bhk},{floors},{cost},{plot}")