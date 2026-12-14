// FUN_140022530 @ 140022530

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_140022530(undefined8 *param_1)

{
  DWORD DVar1;
  BOOL BVar2;
  HMODULE pHVar3;
  undefined8 *puVar4;
  undefined1 auStackY_1b8 [32];
  HINSTANCE__ local_180 [10];
  undefined8 local_158 [3];
  longlong local_140 [29];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_1b8;
  DVar1 = FUN_140017cb0((char *)*param_1);
  *(DWORD *)(param_1 + 1) = DVar1;
  BVar2 = PostMessageW((HWND)param_1[2],0x12,0,0);
  if (BVar2 != 0) {
    return;
  }
  FUN_14001746c(local_140,"PostMessage(WM_QUIT) failed");
  DVar1 = GetLastError();
  pHVar3 = FUN_14001e7d8(local_180,(longlong)local_140,(LPCWSTR)PostMessageW_exref,DVar1,
                         "System error");
  puVar4 = FUN_1400032c0(local_158,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                         ,"`anonymous-namespace\'::RunExecutorWithMsgLoop::run",0xd6);
  FUN_1400171f0(local_58,(longlong *)pHVar3,puVar4);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
}

