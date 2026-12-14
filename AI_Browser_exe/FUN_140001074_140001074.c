// FUN_140001074 @ 140001074

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140001074(void)

{
  _iobuf *p_Var1;
  
  p_Var1 = (_iobuf *)FUN_14003392c(1);
  basic_streambuf<>((undefined8 *)&DAT_140073030);
  _DAT_140073030 = std::basic_filebuf<char,std::char_traits<char>_>::vftable;
  std::basic_filebuf<char,std::char_traits<char>_>::_Init
            ((basic_filebuf<char,std::char_traits<char>_> *)&DAT_140073030,p_Var1,0);
  atexit((_func_5014 *)&LAB_140054bac);
  return;
}

