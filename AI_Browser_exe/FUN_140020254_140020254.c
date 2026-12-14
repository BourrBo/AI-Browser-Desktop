// FUN_140020254 @ 140020254

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined4 FUN_140020254(undefined8 param_1)

{
  undefined4 uVar1;
  bool bVar2;
  BOOL BVar3;
  DWORD DVar4;
  HMODULE pHVar5;
  HANDLE hHandle;
  int *piVar6;
  undefined *puVar7;
  undefined8 *puVar8;
  undefined1 auStackY_228 [32];
  undefined8 local_1c8;
  undefined4 local_1c0;
  HWND local_1b8;
  HINSTANCE__ local_1b0 [6];
  HINSTANCE__ local_198 [6];
  HANDLE local_180;
  MSG local_178;
  longlong local_148 [17];
  undefined **local_c0 [13];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_228;
  local_1c0 = 1;
  local_1c8 = param_1;
  pHVar5 = GetModuleHandleW((LPCWSTR)0x0);
  local_1b8 = CreateWindowExW(0,L"STATIC",L"",0,0,0,0,0,(HWND)0xfffffffffffffffd,(HMENU)0x0,pHVar5,
                              (LPVOID)0x0);
  if (local_1b8 == (HWND)0x0) {
    FUN_14001746c(local_148,"CreateWindowEx() failed");
    DVar4 = GetLastError();
    pHVar5 = FUN_14001e7d8(local_1b0,(longlong)local_148,(LPCWSTR)CreateWindowExW_exref,DVar4,
                           "System error");
    puVar8 = FUN_1400032c0((undefined8 *)local_198,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                           ,"`anonymous-namespace\'::RunExecutorWithMsgLoop::RunExecutorWithMsgLoop"
                           ,0xc6);
    FUN_1400171f0(local_58,(longlong *)pHVar5,puVar8);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
  }
  hHandle = CreateThread((LPSECURITY_ATTRIBUTES)0x0,0,FUN_140022640,&local_1c8,0,(LPDWORD)0x0);
  local_180 = hHandle;
  if (hHandle != (HANDLE)0x0) {
    while( true ) {
      BVar3 = GetMessageW(&local_178,local_1b8,0,0);
      if (BVar3 == 0) {
        DVar4 = WaitForSingleObject(hHandle,0xffffffff);
        if (DVar4 == 0xffffffff) {
          FUN_14001746c(local_148,"WaitForSingleObject() failed");
          DVar4 = GetLastError();
          pHVar5 = FUN_14001e7d8(local_198,(longlong)local_148,(LPCWSTR)WaitForSingleObject_exref,
                                 DVar4,"System error");
          puVar8 = FUN_1400032c0((undefined8 *)local_1b0,
                                 "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                                 ,"`anonymous-namespace\'::RunExecutorWithMsgLoop::apply",0xb5);
          FUN_1400171f0(local_58,(longlong *)pHVar5,puVar8);
                    /* WARNING: Subroutine does not return */
          _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
        }
        piVar6 = (int *)FUN_14001c8bc();
        bVar2 = FUN_14001c930(piVar6,0);
        if (bVar2) {
          FUN_140002e14(local_148,1);
          FUN_1400012f0(local_148,"Executor worker thread terminated. Exit code=");
          FUN_1400176c4(local_148,local_1c0);
          puVar7 = FUN_14001c8bc();
          FUN_140006fb4((longlong)puVar7,0,
                        (undefined1 (*) [32])
                        L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                        ,0xba,(undefined1 (*) [32])
                              L"`anonymous-namespace\'::RunExecutorWithMsgLoop::apply",
                        (longlong)local_148);
          FUN_140003a14((longlong)local_c0);
          local_c0[0] = std::ios_base::vftable;
          std::ios_base::_Ios_base_dtor((ios_base *)local_c0);
        }
        uVar1 = local_1c0;
        CloseHandle(hHandle);
        return uVar1;
      }
      if (BVar3 == -1) break;
      TranslateMessage(&local_178);
      DispatchMessageW(&local_178);
    }
    FUN_14001746c(local_148,"GetMessage() failed");
    DVar4 = GetLastError();
    pHVar5 = FUN_14001e7d8(local_198,(longlong)local_148,(LPCWSTR)GetMessageW_exref,DVar4,
                           "System error");
    puVar8 = FUN_1400032c0((undefined8 *)local_1b0,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                           ,"`anonymous-namespace\'::RunExecutorWithMsgLoop::apply",0xa9);
    FUN_1400171f0(local_58,(longlong *)pHVar5,puVar8);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
  }
  FUN_14001746c(local_148,"CreateThread() failed");
  DVar4 = GetLastError();
  pHVar5 = FUN_14001e7d8(local_198,(longlong)local_148,(LPCWSTR)CreateThread_exref,DVar4,
                         "System error");
  puVar8 = FUN_1400032c0((undefined8 *)local_1b0,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                         ,"`anonymous-namespace\'::RunExecutorWithMsgLoop::apply",0xa2);
  FUN_1400171f0(local_58,(longlong *)pHVar5,puVar8);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
}

