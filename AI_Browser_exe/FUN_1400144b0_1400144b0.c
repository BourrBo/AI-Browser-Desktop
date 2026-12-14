// FUN_1400144b0 @ 1400144b0

void FUN_1400144b0(longlong param_1,undefined8 param_2,char param_3)

{
  undefined1 uVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  char *pcVar4;
  _Cvtvec local_68 [2];
  
  puVar2 = (undefined8 *)FUN_14003a900();
  _Getcvt(local_68);
  *(undefined8 *)(param_1 + 0x10) = 0;
  *(undefined8 *)(param_1 + 0x20) = 0;
  *(undefined8 *)(param_1 + 0x28) = 0;
  pcVar4 = "";
  if (param_3 == '\0') {
    pcVar4 = (char *)puVar2[2];
  }
  _Getcvt(local_68);
  puVar3 = FUN_140008504(pcVar4);
  *(undefined8 **)(param_1 + 0x10) = puVar3;
  puVar3 = FUN_140008504("false");
  *(undefined8 **)(param_1 + 0x20) = puVar3;
  puVar3 = FUN_140008504("true");
  *(undefined8 **)(param_1 + 0x28) = puVar3;
  if (param_3 == '\0') {
    *(undefined1 *)(param_1 + 0x18) = *(undefined1 *)*puVar2;
    uVar1 = *(undefined1 *)puVar2[1];
  }
  else {
    *(undefined1 *)(param_1 + 0x18) = 0x2e;
    uVar1 = 0x2c;
  }
  *(undefined1 *)(param_1 + 0x19) = uVar1;
  return;
}

