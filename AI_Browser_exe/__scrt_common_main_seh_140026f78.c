// __scrt_common_main_seh @ 140026f78

/* Library Function - Single Match
    int __cdecl __scrt_common_main_seh(void)
   
   Library: Visual Studio 2019 Release */

int __cdecl __scrt_common_main_seh(void)

{
  bool bVar1;
  UINT UVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  longlong *plVar5;
  ulonglong uVar6;
  ulonglong *puVar7;
  undefined8 unaff_RBX;
  
  UVar2 = (UINT)unaff_RBX;
  uVar3 = __scrt_initialize_crt(1);
  if ((char)uVar3 == '\0') {
    FUN_1400272c0(7);
  }
  else {
    bVar1 = false;
    uVar3 = __scrt_acquire_startup_lock();
    UVar2 = (UINT)CONCAT71((int7)((ulonglong)unaff_RBX >> 8),(char)uVar3);
    if (DAT_1400738e0 != 1) {
      if (DAT_1400738e0 == 0) {
        DAT_1400738e0 = 1;
        uVar4 = FUN_14003d884((undefined8 *)&DAT_140055470,(undefined8 *)&DAT_1400554b0);
        if ((int)uVar4 != 0) {
          return 0xff;
        }
        FUN_14003d840((undefined8 *)&DAT_1400553e8,(undefined8 *)&DAT_140055468);
        DAT_1400738e0 = 2;
      }
      else {
        bVar1 = true;
      }
      __scrt_release_startup_lock((char)uVar3);
      plVar5 = (longlong *)FUN_140027604();
      if ((*plVar5 != 0) && (uVar6 = FUN_140026d58((longlong)plVar5), (char)uVar6 != '\0')) {
        (*(code *)PTR__guard_dispatch_icall_1400553c0)(0);
      }
      puVar7 = (ulonglong *)FUN_14002760c();
      if ((*puVar7 != 0) && (uVar6 = FUN_140026d58((longlong)puVar7), (char)uVar6 != '\0')) {
        FUN_14003b8a4(*puVar7);
      }
      __scrt_get_show_window_mode();
      _get_wide_winmain_command_line();
      UVar2 = FUN_140022650();
      uVar6 = FUN_140027450();
      if ((char)uVar6 != '\0') {
        if (!bVar1) {
          _cexit();
        }
        __scrt_uninitialize_crt(true,'\0');
        return UVar2;
      }
      goto LAB_1400270d9;
    }
  }
  FUN_1400272c0(7);
LAB_1400270d9:
  FUN_14003b8e4(UVar2);
                    /* WARNING: Subroutine does not return */
  FUN_14003b898(UVar2);
}

