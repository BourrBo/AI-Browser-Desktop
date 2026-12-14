// FUN_14003ee4c @ 14003ee4c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_14003ee4c(undefined1 (*param_1) [32],wchar_t *param_2)

{
  wchar_t wVar1;
  undefined4 uVar2;
  undefined1 (*pauVar3) [32];
  size_t sVar4;
  undefined4 extraout_var;
  undefined4 extraout_var_00;
  longlong *plVar5;
  undefined1 uVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  size_t *psVar9;
  ulonglong uVar10;
  ulonglong uVar11;
  undefined1 auStack_c8 [32];
  longlong local_a8;
  size_t local_a0 [2];
  longlong local_90 [3];
  longlong local_78 [3];
  longlong local_60 [3];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_c8;
  pauVar3 = FUN_140028d10(param_1,0,0x1ca);
  uVar10 = 0;
  psVar9 = local_a0;
  uVar6 = 1;
  uVar8 = uVar10;
  uVar11 = uVar10;
  do {
    while( true ) {
      do {
        uVar7 = uVar8;
        if (3 < uVar7) goto LAB_14003f01e;
        if ((int)uVar11 == 2) {
          sVar4 = 0xffffffffffffffff;
          do {
            sVar4 = sVar4 + 1;
          } while (param_2[sVar4] != L'\0');
        }
        else {
          sVar4 = wcscspn(param_2,L"-_.");
        }
        psVar9[-1] = (size_t)param_2;
        uVar8 = uVar7 + 1;
        *psVar9 = sVar4;
        wVar1 = param_2[sVar4];
        pauVar3 = (undefined1 (*) [32])(ulonglong)(ushort)wVar1;
        param_2 = param_2 + sVar4 + 1;
        *(int *)(psVar9 + 1) = (int)uVar11;
        psVar9 = psVar9 + 3;
        if (wVar1 == L'\0') goto LAB_14003eefe;
        uVar11 = uVar10;
      } while (wVar1 == L'-');
      if (wVar1 != L'.') break;
      uVar11 = 2;
    }
  } while (wVar1 == L'_');
LAB_14003eefe:
  if (uVar7 == 0) {
    uVar8 = FUN_14003f090((short *)param_1,&local_a8);
    return uVar8;
  }
  if (uVar7 == 1) {
    uVar8 = FUN_14003f090((short *)param_1,&local_a8);
    if ((char)uVar8 != '\0') {
      uVar8 = FUN_14003f210((longlong)param_1,local_90);
      if (((char)uVar8 != '\0') ||
         (uVar8 = FUN_14003f11c((longlong)param_1,local_90), (char)uVar8 != '\0'))
      goto LAB_14003f00b;
      plVar5 = local_90;
LAB_14003effc:
      uVar2 = FUN_14003f048((longlong)param_1,plVar5);
      uVar8 = CONCAT44(extraout_var_00,uVar2);
      if ((char)uVar2 != '\0') goto LAB_14003f00b;
    }
  }
  else if (uVar7 == 2) {
    uVar8 = FUN_14003f090((short *)param_1,&local_a8);
    if ((char)uVar8 != '\0') {
      uVar8 = FUN_14003f210((longlong)param_1,local_90);
      if ((char)uVar8 != '\0') {
        uVar8 = FUN_14003f11c((longlong)param_1,local_78);
        if ((char)uVar8 != '\0') goto LAB_14003f00b;
        uVar2 = FUN_14003f048((longlong)param_1,local_78);
        uVar8 = CONCAT44(extraout_var,uVar2);
        if ((char)uVar2 != '\0') goto LAB_14003f00b;
      }
      uVar8 = FUN_14003f11c((longlong)param_1,local_90);
      if ((char)uVar8 != '\0') {
        plVar5 = local_78;
        goto LAB_14003effc;
      }
    }
  }
  else {
    if (uVar7 != 3) {
LAB_14003f01e:
      return (ulonglong)pauVar3 & 0xffffffffffffff00;
    }
    uVar8 = FUN_14003f090((short *)param_1,&local_a8);
    if ((((char)uVar8 != '\0') &&
        (uVar8 = FUN_14003f210((longlong)param_1,local_90), (char)uVar8 != '\0')) &&
       (uVar8 = FUN_14003f11c((longlong)param_1,local_78), (char)uVar8 != '\0')) {
      plVar5 = local_60;
      goto LAB_14003effc;
    }
  }
  uVar6 = 0;
LAB_14003f00b:
  return CONCAT71((int7)(uVar8 >> 8),uVar6);
}

