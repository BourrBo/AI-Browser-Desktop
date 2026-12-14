// FUN_140007518 @ 140007518

ulonglong *
FUN_140007518(longlong param_1,ulonglong *param_2,longlong param_3,int param_4,byte param_5)

{
  longlong lVar1;
  int iVar2;
  ulonglong uVar3;
  longlong lVar4;
  longlong lVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  
  uVar3 = **(ulonglong **)(param_1 + 0x38);
  if ((*(byte *)(param_1 + 0x70) & 2) == 0) {
    uVar7 = **(ulonglong **)(param_1 + 0x40);
    if ((uVar7 != 0) && (*(ulonglong *)(param_1 + 0x68) < uVar7)) {
      *(ulonglong *)(param_1 + 0x68) = uVar7;
    }
  }
  else {
    uVar7 = 0;
  }
  lVar4 = *(longlong *)(param_1 + 0x68);
  lVar5 = **(longlong **)(param_1 + 0x18);
  uVar8 = lVar4 - lVar5 >> 1;
  if (param_4 == 0) {
    uVar6 = 0;
LAB_1400075d8:
    uVar6 = uVar6 + param_3;
    if ((uVar6 <= uVar8) &&
       ((uVar6 == 0 ||
        ((((param_5 & 1) == 0 || (uVar3 != 0)) && (((param_5 & 2) == 0 || (uVar7 != 0)))))))) {
      lVar1 = lVar5 + uVar6 * 2;
      if (((param_5 & 1) != 0) && (uVar3 != 0)) {
        **(longlong **)(param_1 + 0x18) = lVar5;
        **(longlong **)(param_1 + 0x38) = lVar1;
        **(undefined4 **)(param_1 + 0x50) = (int)(lVar4 - lVar1 >> 1);
      }
      if (((param_5 & 2) != 0) && (uVar7 != 0)) {
        iVar2 = **(int **)(param_1 + 0x58);
        lVar4 = **(longlong **)(param_1 + 0x40);
        **(longlong **)(param_1 + 0x20) = lVar5;
        **(longlong **)(param_1 + 0x40) = lVar1;
        **(undefined4 **)(param_1 + 0x58) = (int)((lVar4 + (longlong)iVar2 * 2) - lVar1 >> 1);
      }
      *param_2 = uVar6;
      goto LAB_14000765e;
    }
  }
  else if (param_4 == 1) {
    if ((((param_5 & 3) != 3) &&
        ((uVar6 = uVar3, (param_5 & 1) != 0 || (uVar6 = uVar7, (param_5 & 2) != 0)))) &&
       ((uVar6 != 0 || (lVar5 == 0)))) {
      uVar6 = (longlong)(uVar6 - lVar5) >> 1;
      goto LAB_1400075d8;
    }
  }
  else {
    uVar6 = uVar8;
    if (param_4 == 2) goto LAB_1400075d8;
  }
  *param_2 = 0xffffffffffffffff;
LAB_14000765e:
  param_2[1] = 0;
  param_2[2] = 0;
  return param_2;
}

