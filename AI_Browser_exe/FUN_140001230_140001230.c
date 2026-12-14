// FUN_140001230 @ 140001230

undefined8 *
FUN_140001230(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
             undefined8 *param_5)

{
  undefined8 *puVar1;
  longlong lVar2;
  longlong lVar3;
  
  *param_1 = param_2;
  lVar3 = 0;
  param_1[1] = 0;
  lVar2 = FUN_140026798(0x60);
  param_1[1] = lVar2;
  puVar1 = (undefined8 *)*param_5;
  *(undefined8 *)(lVar2 + 0x20) = 0;
  *(undefined8 *)(lVar2 + 0x28) = 0;
  *(undefined8 *)(lVar2 + 0x30) = 0;
  *(undefined8 *)(lVar2 + 0x38) = 0;
  FUN_140027850((undefined8 *)(lVar2 + 0x20),puVar1,0x20);
  puVar1[2] = 0;
  puVar1[3] = 7;
  *(undefined2 *)puVar1 = 0;
  *(undefined8 *)(lVar2 + 0x40) = 0;
  *(undefined8 *)(lVar2 + 0x48) = 0;
  *(undefined8 *)(lVar2 + 0x50) = 0;
  *(undefined8 *)(lVar2 + 0x58) = 7;
  *(undefined2 *)(lVar2 + 0x40) = 0;
  *(undefined8 *)param_1[1] = param_3;
  *(undefined8 *)(param_1[1] + 8) = param_3;
  *(undefined8 *)(param_1[1] + 0x10) = param_3;
  do {
    *(undefined1 *)(lVar3 + 0x18 + param_1[1]) = 0;
    lVar3 = lVar3 + 1;
  } while (lVar3 < 2);
  return param_1;
}

