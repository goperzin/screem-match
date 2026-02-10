package br.com.leandro.screem_match.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
