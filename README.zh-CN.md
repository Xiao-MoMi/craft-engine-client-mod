# CraftEngine 客户端模组

[查看源代码](https://github.com/Xiao-MoMi/craft-engine-client-mod/branches/all)

[CraftEngine](https://github.com/Xiao-MoMi/craft-engine) 的配套客户端模组，基于 **Fabric** 开发。

## 功能介绍

### 🧱 真正的自定义方块

在未安装本模组的情况下，CraftEngine 需要借用音符盒、绊线等原版方块的状态来实现自定义方块，因此在数量和外观上存在一定的限制。

本模组通过在客户端注册占位方块，由服务端在运行时动态映射自定义方块，从而解除原版方块状态对自定义方块数量及外观的限制，同时保留原版方块的正常功能。

### 🎒 CraftEngine 创造模式物品栏

在创造模式物品栏中新增 **CraftEngine** 分页，实时同步服务端下发的自定义物品。

你可以直接在创造模式下浏览和拿取这些物品，并正常查看其模型与纹理。

### 🔄 取消客户端方块更新

与服务端的自定义方块交互时，客户端会等待服务端确认后再更新方块，避免出现幽灵方块及客户端与服务端方块状态不同步的问题。

### 🖼️ 禁用资源包加载界面

跳过资源包加载界面，使切换服务器及重载资源包时的体验更加流畅。

### 👻 显示配方所需的物品数量

强制在配方书的合成预览中显示各个材料所需的数量。

## 运行环境

- **Minecraft 1.20 ~ 26.4.1**
- **Fabric Loader** + **Fabric API**
- 服务端需安装 **CraftEngine**
- （可选）**Mod Menu** + **Cloth Config**，用于在游戏内修改配置。

## 安装方法

1. 将模组的 Jar 文件放入客户端的 `mods` 文件夹中。
2. 重启游戏即可。

你可以通过 Mod Menu 在游戏内修改配置，也可以直接编辑 `config/craftengine/config.yml` 配置文件。

## 配置说明

| 配置项 | 默认值 | 说明 |
|---|---|---|
| `enable-client-custom-block` | `false` | 启用客户端自定义方块功能，重新进入服务器后生效。 |
| `enable-cancel-block-update` | `false` | 在服务端确认前取消客户端的方块更新，仅在安装了 CraftEngine 的服务器中生效。 |
| `server-side-blocks` | `10000` | 客户端注册的占位方块数量，重启客户端后生效。 |
| `disable-resource-pack-loading-screen` | `false` | 禁用资源包加载界面。 |
| `force-ghost-recipe-show-input-itemstack-count` | `false` | 强制在合成预览中显示所需的材料数量。 |
