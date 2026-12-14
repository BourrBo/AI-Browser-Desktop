// FUN_1400022a0 @ 1400022a0

undefined8 * FUN_1400022a0(longlong *param_1,undefined8 *param_2,ushort *param_3)

{
  longlong lVar1;
  uint uVar2;
  undefined8 *puVar3;
  
  lVar1 = *param_1;
  *(undefined4 *)(param_2 + 1) = 0;
  param_2[2] = lVar1;
  puVar3 = *(undefined8 **)(lVar1 + 8);
  *param_2 = puVar3;
  while (*(char *)((longlong)puVar3 + 0x19) == '\0') {
    *param_2 = puVar3;
    uVar2 = FUN_140005070(puVar3 + 4,param_3);
    if (-1 < (int)uVar2) {
      param_2[2] = puVar3;
      puVar3 = (undefined8 *)*puVar3;
    }
    else {
      puVar3 = (undefined8 *)puVar3[2];
    }
    *(uint *)(param_2 + 1) = (uint)(-1 < (int)uVar2);
  }
  return param_2;
}

