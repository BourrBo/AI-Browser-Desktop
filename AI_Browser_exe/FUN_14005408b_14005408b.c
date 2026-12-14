// FUN_14005408b @ 14005408b

undefined8 FUN_14005408b(undefined8 param_1,longlong param_2)

{
  LPVOID pvVar1;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar2;
  LPVOID pvVar3;
  
  pbVar2 = FUN_140015dcc((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                         (param_2 + 0x150));
  if ((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)(param_2 + 0x170) != pbVar2
     ) {
    if (0xf < *(ulonglong *)(param_2 + 0x188)) {
      pvVar1 = *(LPVOID *)(param_2 + 0x170);
      pvVar3 = pvVar1;
      if ((0xfff < *(ulonglong *)(param_2 + 0x188) + 1) &&
         (pvVar3 = *(LPVOID *)((longlong)pvVar1 + -8),
         0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar3);
    }
    *(undefined8 *)(param_2 + 0x180) = 0;
    *(undefined8 *)(param_2 + 0x188) = 0xf;
    *(undefined1 *)(param_2 + 0x170) = 0;
    FUN_140027850((undefined8 *)(param_2 + 0x170),(undefined8 *)pbVar2,0x20);
    *(undefined8 *)(pbVar2 + 0x10) = 0;
    *(undefined8 *)(pbVar2 + 0x18) = 0xf;
    *pbVar2 = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0;
  }
  if (0xf < *(ulonglong *)(param_2 + 0x168)) {
    pvVar1 = *(LPVOID *)(param_2 + 0x150);
    pvVar3 = pvVar1;
    if ((0xfff < *(ulonglong *)(param_2 + 0x168) + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  DAT_140072d68 = param_2 + 0x170;
  *(char **)(param_2 + 0x150) = "s\\open\\src\\jdk.jpackage\\share\\native\\common\\app.cpp";
  *(char **)(param_2 + 0x158) = "app::launch";
  *(undefined4 *)(param_2 + 0x160) = 0xb8;
  FUN_140016454((undefined8 *)(param_2 + 0x150),*(longlong **)(param_2 + 0x60));
  return 0;
}

