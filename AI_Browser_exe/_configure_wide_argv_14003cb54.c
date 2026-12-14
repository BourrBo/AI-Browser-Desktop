// _configure_wide_argv @ 14003cb54

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    _configure_wide_argv
   
   Library: Visual Studio 2019 Release */

ulonglong _configure_wide_argv(int param_1)

{
  longlong lVar1;
  ulong *puVar2;
  longlong *plVar3;
  ulonglong uVar4;
  ulonglong uVar5;
  longlong *plVar6;
  uint uVar7;
  short *psVar8;
  longlong *local_res10;
  ulonglong local_res18;
  ulonglong local_res20;
  
  uVar5 = 0;
  if (param_1 != 0) {
    if (param_1 - 1U < 2) {
      GetModuleFileNameW((HMODULE)0x0,(LPWSTR)&DAT_140073d30,0x104);
      _DAT_1400746c0 = &DAT_140073d30;
      if ((DAT_1400746e8 == (short *)0x0) || (psVar8 = DAT_1400746e8, *DAT_1400746e8 == 0)) {
        psVar8 = (short *)&DAT_140073d30;
      }
      local_res18 = 0;
      local_res20 = 0;
      FUN_14003c950(psVar8,(undefined8 *)0x0,(short *)0x0,(longlong *)&local_res18,
                    (longlong *)&local_res20);
      uVar4 = local_res18;
      plVar3 = __acrt_allocate_buffer_for_argv(local_res18,local_res20,2);
      if (plVar3 != (longlong *)0x0) {
        FUN_14003c950(psVar8,plVar3,(short *)(plVar3 + uVar4),(longlong *)&local_res18,
                      (longlong *)&local_res20);
        if (param_1 == 1) {
          _DAT_1400746c8 = (int)local_res18 + -1;
          plVar6 = (longlong *)0x0;
          DAT_1400746d8 = plVar3;
        }
        else {
          local_res10 = (longlong *)0x0;
          uVar4 = thunk_FUN_140048358(plVar3,&local_res10);
          plVar6 = local_res10;
          if ((int)uVar4 != 0) {
            FUN_1400403b4(local_res10);
            local_res10 = (longlong *)0x0;
            FUN_1400403b4(plVar3);
            return uVar4 & 0xffffffff;
          }
          _DAT_1400746c8 = 0;
          lVar1 = *local_res10;
          while (lVar1 != 0) {
            local_res10 = local_res10 + 1;
            uVar5 = uVar5 + 1;
            _DAT_1400746c8 = (int)uVar5;
            lVar1 = *local_res10;
          }
          local_res10 = (longlong *)0x0;
          DAT_1400746d8 = plVar6;
          FUN_1400403b4((LPVOID)0x0);
          local_res10 = (longlong *)0x0;
          plVar6 = plVar3;
        }
        FUN_1400403b4(plVar6);
        return 0;
      }
      puVar2 = __doserrno();
      uVar7 = 0xc;
      *puVar2 = 0xc;
      FUN_1400403b4((LPVOID)0x0);
    }
    else {
      puVar2 = __doserrno();
      uVar7 = 0x16;
      *puVar2 = 0x16;
      FUN_14002d030();
    }
    uVar5 = (ulonglong)uVar7;
  }
  return uVar5;
}

