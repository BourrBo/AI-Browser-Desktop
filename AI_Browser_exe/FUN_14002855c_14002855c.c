// FUN_14002855c @ 14002855c

undefined4 * FUN_14002855c(undefined4 *param_1,int *param_2,int param_3)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  byte *pbVar7;
  int iVar8;
  undefined4 uStack_3c;
  undefined4 uStack_2c;
  int *local_28;
  int iStack_20;
  
  iVar5 = 0;
  iVar8 = 0;
  iStack_20 = 0;
  iVar6 = 0;
  local_28 = param_2;
  FUN_1400288ec((longlong)param_2,(longlong)&local_28);
  iVar4 = 0;
  if (*param_2 != 0) {
    pbVar7 = *(byte **)(param_2 + 2);
    iVar6 = 0;
    do {
      iVar3 = iVar5;
      if ((((int)*(undefined8 *)(param_2 + 6) <= param_3) &&
          (param_3 <= (int)((ulonglong)*(undefined8 *)(param_2 + 6) >> 0x20))) &&
         (iVar8 = iVar4, iVar3 = iVar4, iVar6 = iVar4, iVar5 == 0)) {
        iVar8 = 0;
        iVar3 = iVar5;
      }
      iVar5 = iVar3;
      iVar4 = iVar4 + 1;
      bVar1 = (&DAT_140059598)[*pbVar7 & 0xf];
      pbVar7 = pbVar7 + -(longlong)(char)(&DAT_140059588)[*pbVar7 & 0xf];
      uVar2 = *(uint *)(pbVar7 + -4);
      *(byte **)(param_2 + 2) = pbVar7;
      param_2[6] = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar7 & 0xf];
      pbVar7 = pbVar7 + -(longlong)(char)(&DAT_140059588)[*pbVar7 & 0xf];
      uVar2 = *(uint *)(pbVar7 + -4);
      *(byte **)(param_2 + 2) = pbVar7;
      param_2[7] = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar7 & 0xf];
      pbVar7 = pbVar7 + -(longlong)(char)(&DAT_140059588)[*pbVar7 & 0xf];
      uVar2 = *(uint *)(pbVar7 + -4);
      *(byte **)(param_2 + 2) = pbVar7;
      param_2[8] = uVar2 >> (bVar1 & 0x1f);
      iVar3 = *(int *)pbVar7;
      pbVar7 = pbVar7 + 4;
      *(byte **)(param_2 + 2) = pbVar7;
      param_2[9] = iVar3;
    } while (iVar4 != *param_2);
  }
  iStack_20 = iVar8;
  local_28 = param_2;
  FUN_1400288ec((longlong)param_2,(longlong)&local_28);
  *(int **)param_1 = param_2;
  param_1[2] = iVar8;
  param_1[3] = uStack_3c;
  *(int **)(param_1 + 4) = param_2;
  *(ulonglong *)(param_1 + 6) = CONCAT44(uStack_2c,iVar6 + 1);
  return param_1;
}

