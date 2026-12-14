// FUN_1400288ec @ 1400288ec

void FUN_1400288ec(longlong param_1,longlong param_2)

{
  byte bVar1;
  uint uVar2;
  undefined4 uVar3;
  int iVar4;
  byte *pbVar5;
  byte *pbVar6;
  ulonglong uVar7;
  
  pbVar6 = *(byte **)(param_1 + 0x10);
  *(byte **)(param_1 + 8) = pbVar6;
  bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
  pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
  uVar2 = *(uint *)(pbVar6 + -4);
  *(byte **)(param_1 + 8) = pbVar6;
  *(uint *)(param_1 + 0x18) = uVar2 >> (bVar1 & 0x1f);
  bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
  pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
  uVar2 = *(uint *)(pbVar6 + -4);
  *(byte **)(param_1 + 8) = pbVar6;
  *(uint *)(param_1 + 0x1c) = uVar2 >> (bVar1 & 0x1f);
  bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
  pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
  uVar2 = *(uint *)(pbVar6 + -4);
  *(byte **)(param_1 + 8) = pbVar6;
  *(uint *)(param_1 + 0x20) = uVar2 >> (bVar1 & 0x1f);
  uVar3 = *(undefined4 *)pbVar6;
  pbVar6 = pbVar6 + 4;
  iVar4 = *(int *)(param_2 + 8);
  *(byte **)(param_1 + 8) = pbVar6;
  *(undefined4 *)(param_1 + 0x24) = uVar3;
  if (iVar4 != 0) {
    uVar7 = (ulonglong)*(uint *)(param_2 + 8);
    do {
      bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
      pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
      uVar2 = *(uint *)(pbVar6 + -4);
      *(byte **)(param_1 + 8) = pbVar6;
      *(uint *)(param_1 + 0x18) = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
      pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
      uVar2 = *(uint *)(pbVar6 + -4);
      *(byte **)(param_1 + 8) = pbVar6;
      *(uint *)(param_1 + 0x1c) = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar6 & 0xf];
      pbVar6 = pbVar6 + -(longlong)(char)(&DAT_140059588)[*pbVar6 & 0xf];
      uVar2 = *(uint *)(pbVar6 + -4);
      pbVar5 = pbVar6 + 4;
      *(byte **)(param_1 + 8) = pbVar6;
      *(uint *)(param_1 + 0x20) = uVar2 >> (bVar1 & 0x1f);
      uVar3 = *(undefined4 *)pbVar6;
      *(byte **)(param_1 + 8) = pbVar5;
      *(undefined4 *)(param_1 + 0x24) = uVar3;
      bVar1 = (&DAT_140059598)[*pbVar5 & 0xf];
      pbVar5 = pbVar5 + -(longlong)(char)(&DAT_140059588)[*pbVar5 & 0xf];
      uVar2 = *(uint *)(pbVar5 + -4);
      *(byte **)(param_1 + 8) = pbVar5;
      *(uint *)(param_1 + 0x18) = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar5 & 0xf];
      pbVar5 = pbVar5 + -(longlong)(char)(&DAT_140059588)[*pbVar5 & 0xf];
      uVar2 = *(uint *)(pbVar5 + -4);
      *(byte **)(param_1 + 8) = pbVar5;
      *(uint *)(param_1 + 0x1c) = uVar2 >> (bVar1 & 0x1f);
      bVar1 = (&DAT_140059598)[*pbVar5 & 0xf];
      pbVar5 = pbVar5 + -(longlong)(char)(&DAT_140059588)[*pbVar5 & 0xf];
      uVar2 = *(uint *)(pbVar5 + -4);
      pbVar6 = pbVar5 + 4;
      *(byte **)(param_1 + 8) = pbVar5;
      *(uint *)(param_1 + 0x20) = uVar2 >> (bVar1 & 0x1f);
      uVar3 = *(undefined4 *)pbVar5;
      *(byte **)(param_1 + 8) = pbVar6;
      *(undefined4 *)(param_1 + 0x24) = uVar3;
      uVar7 = uVar7 - 1;
    } while (uVar7 != 0);
  }
  return;
}

