// FUN_140053fff @ 140053fff

void FUN_140053fff(undefined8 param_1,longlong param_2)

{
  longlong *plVar1;
  char *pcVar2;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar3;
  
  plVar1 = FUN_1400034a4((longlong *)(param_2 + 0x68));
  pcVar2 = (char *)(**(code **)**(undefined8 **)(param_2 + 0x50))();
  plVar1 = FUN_1400015f4(plVar1,pcVar2);
  pbVar3 = FUN_1400077c4((longlong)plVar1,
                         (basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                         (param_2 + 0x150));
  FUN_140019df4((longlong *)(param_2 + 0x170),(longlong *)pbVar3);
  FID_conflict__Tidy_deallocate((longlong *)(param_2 + 0x150));
  FUN_140003d70(param_2 + 0x68);
  DAT_140072d68 = param_2 + 0x170;
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}

