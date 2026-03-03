import sys
import cv2
import numpy as np
import os

def analyze():
    # Check if file argument is provided
    if len(sys.argv) < 2:
        print("0,Error,0,0,NoFilePathProvided")
        return

    image_path = sys.argv[1]

    # Check if file actually exists
    if not os.path.exists(image_path):
        print("0,Error,0,0,FileNotFound")
        return

    img = cv2.imread(image_path)

    # Check if image was loaded correctly
    if img is None:
        print("0,Error,0,0,InvalidImageFormat")
        return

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

    # Single line output for Java to read
    print(f"{area},{bhk},{floors},{cost},{plot}")

if __name__ == "__main__":
    analyze()