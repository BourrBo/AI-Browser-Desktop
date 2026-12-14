// FUN_14002489c @ 14002489c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

basic_string<char,std::char_traits<char>,std::allocator<char>_> *
FUN_14002489c(basic_string<char,std::char_traits<char>,std::allocator<char>_> *param_1,
             LPCWSTR param_2,UINT param_3)

{
  LPCWSTR pWVar1;
  int cbMultiByte;
  int iVar2;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar3;
  undefined8 *puVar4;
  ulonglong uVar5;
  LPCWSTR lpWideCharStr;
  undefined1 auStackY_e8 [32];
  undefined8 local_98 [4];
  undefined8 local_78 [8];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_e8;
  *(undefined8 *)param_1 = 0;
  *(undefined8 *)(param_1 + 8) = 0;
  *(undefined8 *)(param_1 + 0x10) = 0;
  *(undefined8 *)(param_1 + 0x10) = 0;
  *(undefined8 *)(param_1 + 0x18) = 0xf;
  *param_1 = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0;
  lpWideCharStr = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    lpWideCharStr = *(LPCWSTR *)param_2;
  }
  pWVar1 = param_2 + 8;
  cbMultiByte = WideCharToMultiByte(param_3,0,lpWideCharStr,*(int *)pWVar1,(LPSTR)0x0,0,(LPCSTR)0x0,
                                    (LPBOOL)0x0);
  uVar5 = (ulonglong)cbMultiByte;
  if (cbMultiByte < 0) {
    puVar4 = FUN_1400032c0(local_98,
                           "s\\open\\src\\jdk.jpackage\\share\\native\\common\\tstrings.cpp",
                           "tstrings::`anonymous-namespace\'::toMultiByte",0xdb);
    FUN_1400193d4(local_78,"Unexpected reply from WideCharToMultiByte()",puVar4);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
  }
  if (cbMultiByte != 0) {
    if (*(ulonglong *)(param_1 + 0x10) < uVar5) {
      std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append
                (param_1,uVar5 - *(longlong *)(param_1 + 0x10),'\0');
    }
    else {
      *(ulonglong *)(param_1 + 0x10) = uVar5;
      pbVar3 = param_1;
      if (0xf < *(ulonglong *)(param_1 + 0x18)) {
        pbVar3 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)param_1;
      }
      pbVar3[uVar5] = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0;
    }
    pbVar3 = param_1;
    if (0xf < *(ulonglong *)(param_1 + 0x18)) {
      pbVar3 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)param_1;
    }
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(LPCWSTR *)param_2;
    }
    iVar2 = WideCharToMultiByte(param_3,0,param_2,*(int *)pWVar1,(LPSTR)pbVar3,cbMultiByte,
                                (LPCSTR)0x0,(LPBOOL)0x0);
    if (cbMultiByte != iVar2) {
      puVar4 = FUN_1400032c0(local_98,
                             "s\\open\\src\\jdk.jpackage\\share\\native\\common\\tstrings.cpp",
                             "tstrings::`anonymous-namespace\'::toMultiByte",0xeb);
      FUN_1400193d4(local_78,"Unexpected reply from WideCharToMultiByte()",puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
    }
  }
  return param_1;
}

