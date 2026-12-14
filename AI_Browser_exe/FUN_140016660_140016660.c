// FUN_140016660 @ 140016660

ulonglong *
FUN_140016660(longlong param_1,ulonglong *param_2,longlong param_3,int param_4,byte param_5)

{
  longlong lVar1;
  int iVar2;
  ulonglong uVar3;
  longlong lVar4;
  longlong lVar5;
  undefined8 uVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  ulonglong uVar9;
  
  uVar3 = **(ulonglong **)(param_1 + 0x38);
  if ((*(byte *)(param_1 + 0x70) & 2) == 0) {
    uVar8 = **(ulonglong **)(param_1 + 0x40);
    if ((uVar8 != 0) && (*(ulonglong *)(param_1 + 0x68) < uVar8)) {
      *(ulonglong *)(param_1 + 0x68) = uVar8;
    }
  }
  else {
    uVar8 = 0;
  }
  lVar4 = *(longlong *)(param_1 + 0x68);
  lVar5 = **(longlong **)(param_1 + 0x18);
  uVar9 = lVar4 - lVar5;
  if (param_4 == 0) {
    uVar7 = 0;
LAB_14001671b:
    uVar7 = uVar7 + param_3;
    if ((uVar7 <= uVar9) &&
       ((uVar7 == 0 ||
        ((((param_5 & 1) == 0 || (uVar3 != 0)) && (((param_5 & 2) == 0 || (uVar8 != 0)))))))) {
      lVar1 = lVar5 + uVar7;
      if (((param_5 & 1) != 0) && (uVar3 != 0)) {
        **(longlong **)(param_1 + 0x18) = lVar5;
        **(longlong **)(param_1 + 0x38) = lVar1;
        **(int **)(param_1 + 0x50) = (int)lVar4 - (int)lVar1;
      }
      if (((param_5 & 2) != 0) && (uVar8 != 0)) {
        iVar2 = **(int **)(param_1 + 0x58);
        uVar6 = **(undefined8 **)(param_1 + 0x40);
        **(longlong **)(param_1 + 0x20) = lVar5;
        **(longlong **)(param_1 + 0x40) = lVar1;
        **(int **)(param_1 + 0x58) = (iVar2 + (int)uVar6) - (int)lVar1;
      }
      *param_2 = uVar7;
      goto LAB_14001679a;
    }
  }
  else if (param_4 == 1) {
    if ((((param_5 & 3) != 3) &&
        ((uVar7 = uVar3, (param_5 & 1) != 0 || (uVar7 = uVar8, (param_5 & 2) != 0)))) &&
       ((uVar7 != 0 || (lVar5 == 0)))) {
      uVar7 = uVar7 - lVar5;
      goto LAB_14001671b;
    }
  }
  else {
    uVar7 = uVar9;
    if (param_4 == 2) goto LAB_14001671b;
  }
  *param_2 = 0xffffffffffffffff;
LAB_14001679a:
  param_2[1] = 0;
  param_2[2] = 0;
  return param_2;
}

