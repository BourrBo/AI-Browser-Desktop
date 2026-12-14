// FUN_14001fe68 @ 14001fe68

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001fe68(longlong param_1)

{
  longlong *plVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined1 auStack_178 [32];
  undefined8 local_158 [3];
  longlong local_140 [29];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_178;
  if (*(longlong *)(param_1 + 0x28) != 0) {
    return;
  }
  plVar1 = FUN_1400034a4(local_140);
  puVar2 = FUN_1400032c0(local_158,"s\\open\\src\\jdk.jpackage\\share\\native\\common\\Dll.h",
                         "DllFunction<void * (__cdecl*)(unsigned short const *)>::operator void *(__cdecl *)(const unsigned short *)"
                         ,0x9f);
  puVar3 = (undefined8 *)FUN_14000465c(param_1);
  plVar1 = FUN_140009f54(plVar1,(LPCSTR)(param_1 + 0x30));
  plVar1 = FUN_1400015f4(plVar1,"() function is not available in ");
  plVar1 = FUN_140003ec4(plVar1,puVar3);
  FUN_140007140(local_58,(longlong)plVar1,puVar2);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f4c0);
}

