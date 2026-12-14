// FUN_14002bc08 @ 14002bc08

void FUN_14002bc08(longlong param_1)

{
  byte bVar1;
  byte bVar2;
  undefined4 uVar3;
  int iVar4;
  uint uVar5;
  ulonglong uVar6;
  byte *pbVar7;
  byte *pbVar8;
  
  *(undefined1 *)(param_1 + 0x18) = 0;
  *(undefined8 *)(param_1 + 0x1c) = 0;
  *(undefined8 *)(param_1 + 0x24) = 0;
  *(undefined8 *)(param_1 + 0x30) = 0;
  *(undefined8 *)(param_1 + 0x38) = 0;
  bVar1 = **(byte **)(param_1 + 8);
  pbVar7 = *(byte **)(param_1 + 8) + 1;
  *(byte *)(param_1 + 0x18) = bVar1;
  *(byte **)(param_1 + 8) = pbVar7;
  if ((bVar1 & 1) != 0) {
    bVar2 = *pbVar7;
    pbVar7 = pbVar7 + -(longlong)(char)(&DAT_140059588)[bVar2 & 0xf];
    *(uint *)(param_1 + 0x1c) = *(uint *)(pbVar7 + -4) >> ((&DAT_140059598)[bVar2 & 0xf] & 0x1f);
    *(byte **)(param_1 + 8) = pbVar7;
  }
  if ((bVar1 & 2) != 0) {
    uVar3 = *(undefined4 *)pbVar7;
    pbVar7 = pbVar7 + 4;
    *(byte **)(param_1 + 8) = pbVar7;
    *(undefined4 *)(param_1 + 0x20) = uVar3;
  }
  if ((bVar1 & 4) != 0) {
    bVar2 = *pbVar7;
    pbVar7 = pbVar7 + -(longlong)(char)(&DAT_140059588)[bVar2 & 0xf];
    *(uint *)(param_1 + 0x24) = *(uint *)(pbVar7 + -4) >> ((&DAT_140059598)[bVar2 & 0xf] & 0x1f);
    *(byte **)(param_1 + 8) = pbVar7;
  }
  pbVar8 = pbVar7 + 4;
  *(undefined4 *)(param_1 + 0x28) = *(undefined4 *)pbVar7;
  *(byte **)(param_1 + 8) = pbVar8;
  if ((bVar1 & 8) == 0) {
    if ((bVar1 & 0x30) == 0x10) {
      bVar1 = (&DAT_140059598)[*pbVar8 & 0xf];
      uVar5 = *(uint *)(((longlong)pbVar8 - (longlong)(char)(&DAT_140059588)[*pbVar8 & 0xf]) + -4);
      *(longlong *)(param_1 + 8) =
           (longlong)pbVar8 - (longlong)(char)(&DAT_140059588)[*pbVar8 & 0xf];
      *(ulonglong *)(param_1 + 0x30) =
           (ulonglong)(*(int *)(param_1 + 0x48) + (uVar5 >> (bVar1 & 0x1f)));
      return;
    }
    if ((bVar1 & 0x30) != 0x20) {
      return;
    }
    bVar1 = (&DAT_140059598)[*pbVar8 & 0xf];
    pbVar8 = pbVar8 + -(longlong)(char)(&DAT_140059588)[*pbVar8 & 0xf];
    uVar5 = *(uint *)(pbVar8 + -4);
    *(byte **)(param_1 + 8) = pbVar8;
    *(ulonglong *)(param_1 + 0x30) =
         (ulonglong)(*(int *)(param_1 + 0x48) + (uVar5 >> (bVar1 & 0x1f)));
    bVar1 = (&DAT_140059598)[*pbVar8 & 0xf];
    uVar5 = *(uint *)(((longlong)pbVar8 - (longlong)(char)(&DAT_140059588)[*pbVar8 & 0xf]) + -4);
    *(longlong *)(param_1 + 8) = (longlong)pbVar8 - (longlong)(char)(&DAT_140059588)[*pbVar8 & 0xf];
    uVar6 = (ulonglong)(*(int *)(param_1 + 0x48) + (uVar5 >> (bVar1 & 0x1f)));
  }
  else {
    if ((bVar1 & 0x30) == 0x10) {
      iVar4 = *(int *)pbVar8;
      *(byte **)(param_1 + 8) = pbVar7 + 8;
      *(longlong *)(param_1 + 0x30) = (longlong)iVar4;
      return;
    }
    if ((bVar1 & 0x30) != 0x20) {
      return;
    }
    iVar4 = *(int *)pbVar8;
    *(byte **)(param_1 + 8) = pbVar7 + 8;
    *(longlong *)(param_1 + 0x30) = (longlong)iVar4;
    uVar6 = (ulonglong)*(int *)(pbVar7 + 8);
    *(byte **)(param_1 + 8) = pbVar7 + 0xc;
  }
  *(ulonglong *)(param_1 + 0x38) = uVar6;
  return;
}

