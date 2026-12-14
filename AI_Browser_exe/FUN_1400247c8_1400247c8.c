// FUN_1400247c8 @ 1400247c8

ushort * FUN_1400247c8(ushort *param_1,undefined8 *param_2)

{
  int iVar1;
  undefined8 *puVar2;
  longlong lVar3;
  ushort *puVar4;
  ushort *puVar5;
  ushort *puVar6;
  
  param_1[0] = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[6] = 0;
  param_1[7] = 0;
  param_1[8] = 0;
  param_1[9] = 0;
  param_1[10] = 0;
  param_1[0xb] = 0;
  param_1[0xc] = 0;
  param_1[0xd] = 0;
  param_1[0xe] = 0;
  param_1[0xf] = 0;
  puVar2 = param_2;
  if (7 < (ulonglong)param_2[3]) {
    puVar2 = (undefined8 *)*param_2;
  }
  FUN_140001b00((undefined8 *)param_1,puVar2,param_2[2]);
  puVar4 = param_1;
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    puVar4 = *(ushort **)param_1;
  }
  lVar3 = *(longlong *)(param_1 + 8);
  puVar5 = puVar4 + lVar3;
  puVar6 = param_1;
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    puVar6 = *(ushort **)param_1;
  }
  if (puVar6 != puVar5) {
    do {
      iVar1 = tolower((uint)*puVar6);
      *puVar4 = (ushort)iVar1;
      puVar4 = puVar4 + 1;
      puVar6 = puVar6 + 1;
    } while (puVar6 != puVar5);
    lVar3 = *(longlong *)(param_1 + 8);
  }
  puVar5 = param_1;
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    puVar5 = *(ushort **)param_1;
  }
  if (puVar4 != puVar5 + lVar3) {
    param_1[8] = 0;
    param_1[9] = 0;
    param_1[10] = 0;
    param_1[0xb] = 0;
    puVar4 = param_1;
    if (7 < *(ulonglong *)(param_1 + 0xc)) {
      puVar4 = *(ushort **)param_1;
    }
    *puVar4 = 0;
  }
  return param_1;
}

