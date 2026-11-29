#!/bin/bash

# 目标目录
TARGET_DIR="/Users/devin/project/thirdPrject/unitree-sum"

# 确保目标目录存在
mkdir -p "$TARGET_DIR"

# 切换到目标目录
cd "$TARGET_DIR"

# 仓库克隆 URL 列表
repos=("https://github.com/unitreerobotics/unitree_ros2_to_real.git"
"https://github.com/unitreerobotics/z1_ros.git"
"https://github.com/unitreerobotics/z1_controller.git"
"https://github.com/unitreerobotics/z1_sdk.git"
"https://github.com/unitreerobotics/Acknowledgement.git"
"https://github.com/unitreerobotics/unitree_actuator_sdk.git"
"https://github.com/unitreerobotics/unitree_guide.git"
"https://github.com/unitreerobotics/z1_joystick.git"
"https://github.com/unitreerobotics/unilidar_sdk.git"
"https://github.com/unitreerobotics/point_lio_unilidar.git"
"https://github.com/unitreerobotics/unitree_sdk2.git"
"https://github.com/unitreerobotics/unitree_rl_gym.git"
"https://github.com/unitreerobotics/unitree_ros2.git"
"https://github.com/unitreerobotics/.github.git"
"https://github.com/unitreerobotics/unitree_sdk2_python.git"
"https://github.com/unitreerobotics/unitree_model.git"
"https://github.com/unitreerobotics/unitree_dds_wrapper.git"
"https://github.com/unitreerobotics/xr_teleoperate.git"
"https://github.com/unitreerobotics/kinect_teleoperate.git"
"https://github.com/unitreerobotics/unitree_lerobot.git"
"https://github.com/unitreerobotics/unilidar_sdk2.git"
"https://github.com/unitreerobotics/Qmini.git"
"https://github.com/unitreerobotics/unitree_rl_lab.git"
"https://github.com/unitreerobotics/unitree_sim_isaaclab.git"
"https://github.com/unitreerobotics/televuer.git"
"https://github.com/unitreerobotics/dex1_1_service.git"
"https://github.com/unitreerobotics/brainco_hand_service.git"
"https://github.com/unitreerobotics/dfx_inspire_service.git"
"https://github.com/unitreerobotics/unifolm-world-model-action.git"
"https://github.com/unitreerobotics/unitree-app-templates.git"
"https://github.com/unitreerobotics/teleimager.git"
"https://github.com/unitreerobotics/unifolm-vla.git"
"https://github.com/unitreerobotics/unitree_rl_mjlab.git"
"https://github.com/unitreerobotics/logging-mp.git")

# 克隆所有仓库
for repo in "${repos[@]}"; do
    echo "Cloning $repo..."
    git clone "$repo"
    if [ $? -eq 0 ]; then
        echo "Successfully cloned $repo"
    else
        echo "Failed to clone $repo"
    fi
    echo ""
done

echo "All cloning operations completed!"