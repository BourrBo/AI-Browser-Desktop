// FUN_140015dcc @ 140015dcc

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

basic_string<char,std::char_traits<char>,std::allocator<char>_> *
FUN_140015dcc(basic_string<char,std::char_traits<char>,std::allocator<char>_> *param_1)

{
  int iVar1;
  ulong *puVar2;
  size_t sVar3;
  undefined1 auStack_1138 [40];
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *local_1110;
  longlong local_1108 [17];
  undefined **local_1080 [13];
  WCHAR local_1018 [2048];
  ulonglong local_18;
  undefined8 uStack_10;
  
  uStack_10 = 0x140015dd8;
  local_18 = DAT_140071348 ^ (ulonglong)auStack_1138;
  local_1110 = param_1;
  puVar2 = __doserrno();
  iVar1 = FUN_14003a9a0(local_1018,0x800,*puVar2);
  if (iVar1 == 0) {
    FUN_140002e14(local_1108,1);
    FUN_140012c04(local_1108,(undefined1 (*) [32])local_1018);
    FUN_1400077c4((longlong)local_1108,param_1);
    FUN_140003a14((longlong)local_1080);
    local_1080[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_1080);
  }
  else {
    *(undefined8 *)param_1 = 0;
    *(undefined8 *)(param_1 + 8) = 0;
    *(undefined8 *)(param_1 + 0x10) = 0;
    *(undefined8 *)(param_1 + 0x18) = 0;
    sVar3 = strlen("");
    FUN_140001854((undefined8 *)param_1,(undefined8 *)&DAT_14005557d,sVar3);
  }
  return param_1;
}

