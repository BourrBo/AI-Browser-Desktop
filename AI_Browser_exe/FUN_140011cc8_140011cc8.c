// FUN_140011cc8 @ 140011cc8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

int FUN_140011cc8(longlong param_1,int param_2)

{
  ulonglong *puVar1;
  byte *pbVar2;
  longlong lVar3;
  undefined8 uVar4;
  longlong *plVar5;
  int iVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  byte bVar9;
  bool bVar10;
  undefined1 auStack_98 [32];
  byte **local_78;
  undefined1 *local_70;
  ulonglong *local_68;
  longlong *local_60;
  byte local_58;
  undefined1 local_57 [7];
  longlong local_50;
  byte *local_48;
  undefined1 local_40 [32];
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_98;
  if (param_2 == -1) {
    return 0;
  }
  puVar1 = *(ulonglong **)(param_1 + 0x40);
  bVar9 = (byte)param_2;
  if (*puVar1 != 0) {
    iVar6 = **(int **)(param_1 + 0x58);
    if (*puVar1 < (longlong)iVar6 + *puVar1) {
      **(int **)(param_1 + 0x58) = iVar6 + -1;
      pbVar2 = (byte *)**(longlong **)(param_1 + 0x40);
      **(longlong **)(param_1 + 0x40) = (longlong)(pbVar2 + 1);
      *pbVar2 = bVar9;
      return param_2;
    }
  }
  if (*(longlong *)(param_1 + 0x80) == 0) {
    return -1;
  }
  if (**(longlong **)(param_1 + 0x18) == param_1 + 0x70) {
    lVar3 = *(longlong *)(param_1 + 0x88);
    uVar4 = *(undefined8 *)(param_1 + 0x90);
    **(longlong **)(param_1 + 0x18) = lVar3;
    **(longlong **)(param_1 + 0x38) = lVar3;
    **(int **)(param_1 + 0x50) = (int)uVar4 - (int)lVar3;
  }
  plVar5 = *(longlong **)(param_1 + 0x68);
  if (plVar5 != (longlong *)0x0) {
    local_60 = &local_50;
    local_68 = &local_20;
    local_70 = local_40;
    local_78 = &local_48;
    local_58 = bVar9;
    iVar6 = (**(code **)(*plVar5 + 0x38))(plVar5,param_1 + 0x74,&local_58,local_57);
    if ((iVar6 == 0) || (iVar6 == 1)) {
      uVar7 = local_50 - (longlong)local_40;
      if ((uVar7 != 0) &&
         (uVar8 = FUN_140034e70(local_40,1,uVar7,*(longlong *)(param_1 + 0x80)), uVar7 != uVar8)) {
        return -1;
      }
      *(undefined1 *)(param_1 + 0x71) = 1;
      bVar10 = local_48 == &local_58;
      goto LAB_140011e1a;
    }
    bVar9 = local_58;
    if (iVar6 != 3) {
      return -1;
    }
  }
  uVar7 = FUN_140034364(bVar9,*(FILE **)(param_1 + 0x80));
  bVar10 = (int)uVar7 == -1;
LAB_140011e1a:
  iVar6 = -1;
  if (!bVar10) {
    iVar6 = param_2;
  }
  return iVar6;
}

