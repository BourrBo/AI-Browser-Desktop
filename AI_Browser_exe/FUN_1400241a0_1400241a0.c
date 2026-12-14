// FUN_1400241a0 @ 1400241a0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

LPWSTR FUN_1400241a0(LPWSTR param_1,LPCSTR param_2,UINT param_3)

{
  int *piVar1;
  int cchWideChar;
  int iVar2;
  LPWSTR pWVar3;
  undefined8 *puVar4;
  ulonglong uVar5;
  LPCSTR lpMultiByteStr;
  undefined1 auStackY_d8 [32];
  undefined8 local_98 [4];
  undefined8 local_78 [8];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_d8;
  param_1[0] = L'\0';
  param_1[1] = L'\0';
  param_1[2] = L'\0';
  param_1[3] = L'\0';
  param_1[4] = L'\0';
  param_1[5] = L'\0';
  param_1[6] = L'\0';
  param_1[7] = L'\0';
  param_1[8] = L'\0';
  param_1[9] = L'\0';
  param_1[10] = L'\0';
  param_1[0xb] = L'\0';
  param_1[0xc] = L'\a';
  param_1[0xd] = L'\0';
  param_1[0xe] = L'\0';
  param_1[0xf] = L'\0';
  *param_1 = L'\0';
  lpMultiByteStr = param_2;
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    lpMultiByteStr = *(LPCSTR *)param_2;
  }
  piVar1 = (int *)(param_2 + 0x10);
  cchWideChar = MultiByteToWideChar(param_3,8,lpMultiByteStr,*piVar1,(LPWSTR)0x0,0);
  uVar5 = (ulonglong)cchWideChar;
  if (cchWideChar < 0) {
    puVar4 = FUN_1400032c0(local_98,
                           "s\\open\\src\\jdk.jpackage\\share\\native\\common\\tstrings.cpp",
                           "tstrings::`anonymous-namespace\'::fromMultiByte",0xfd);
    FUN_1400193d4(local_78,"Unexpected reply from MultiByteToWideChar()",puVar4);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
  }
  if (cchWideChar != 0) {
    if (*(ulonglong *)(param_1 + 8) < uVar5) {
      FUN_140018a4c((undefined8 *)param_1,uVar5 - *(longlong *)(param_1 + 8),0);
    }
    else {
      *(ulonglong *)(param_1 + 8) = uVar5;
      pWVar3 = param_1;
      if (7 < *(ulonglong *)(param_1 + 0xc)) {
        pWVar3 = *(LPWSTR *)param_1;
      }
      pWVar3[uVar5] = L'\0';
    }
    pWVar3 = param_1;
    if (7 < *(ulonglong *)(param_1 + 0xc)) {
      pWVar3 = *(LPWSTR *)param_1;
    }
    if (0xf < *(ulonglong *)(param_2 + 0x18)) {
      param_2 = *(LPCSTR *)param_2;
    }
    iVar2 = MultiByteToWideChar(param_3,8,param_2,*piVar1,pWVar3,cchWideChar);
    if (cchWideChar != iVar2) {
      puVar4 = FUN_1400032c0(local_98,
                             "s\\open\\src\\jdk.jpackage\\share\\native\\common\\tstrings.cpp",
                             "tstrings::`anonymous-namespace\'::fromMultiByte",0x10b);
      FUN_1400193d4(local_78,"Unexpected reply from MultiByteToWideChar()",puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
    }
  }
  return param_1;
}

